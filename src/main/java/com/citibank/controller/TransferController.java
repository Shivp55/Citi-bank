package com.citibank.controller;

import com.citibank.dao.AmountDao;
import com.citibank.dao.CustomerDao;
import com.citibank.dao.TransactionDao;
import com.citibank.model.Customer;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet(name = "TransferController", urlPatterns = {"/transfer"})
public class TransferController extends HttpServlet {
    private final AmountDao amountDao = new AmountDao();
    private final CustomerDao customerDao = new CustomerDao();
    private final TransactionDao txDao = new TransactionDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/WEB-INF/jsp/login.jsp");
            return;
        }
        int userId = (Integer) session.getAttribute("userId");
        String toEmail = req.getParameter("toEmail");
        String amountStr = req.getParameter("amount");
        try {
            BigDecimal amount = new BigDecimal(amountStr);
            Customer to = customerDao.findByEmail(toEmail);
            if (to == null) {
                resp.sendRedirect(req.getContextPath() + "/dashboard.jsp?err=Recipient+not+found");
                return;
            }
            boolean ok = amountDao.withdraw(userId, amount);
            if (!ok) {
                resp.sendRedirect(req.getContextPath() + "/dashboard.jsp?err=Insufficient+funds");
                return;
            }
            amountDao.deposit(to.getId(), amount);
            txDao.record(userId, amount.negate(), "Transfer to " + toEmail);
            txDao.record(to.getId(), amount, "Transfer from user " + userId);
            resp.sendRedirect(req.getContextPath() + "/dashboard.jsp?ok=1");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendError(405);
    }
}
