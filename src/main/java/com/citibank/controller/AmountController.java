package com.citibank.controller;

import com.citibank.dao.AmountDao;
import com.citibank.dao.TransactionDao;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet(name = "AmountController", urlPatterns = {"/amount"})
public class AmountController extends HttpServlet {
    private final AmountDao amountDao = new AmountDao();
    private final TransactionDao txDao = new TransactionDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect(req.getContextPath() + "/WEB-INF/jsp/login.jsp");
            return;
        }
        int userId = (Integer) session.getAttribute("userId");
        String action = req.getParameter("action");
        try {
            if ("deposit".equalsIgnoreCase(action)) {
                BigDecimal amount = new BigDecimal(req.getParameter("amount"));
                amountDao.deposit(userId, amount);
                txDao.record(userId, amount, "Deposit");
                resp.sendRedirect(req.getContextPath() + "/dashboard.jsp?ok=1");
            } else if ("withdraw".equalsIgnoreCase(action)) {
                BigDecimal amount = new BigDecimal(req.getParameter("amount"));
                boolean ok = amountDao.withdraw(userId, amount);
                if (ok) {
                    txDao.record(userId, amount.negate(), "Withdraw");
                    resp.sendRedirect(req.getContextPath() + "/dashboard.jsp?ok=1");
                } else {
                    resp.sendRedirect(req.getContextPath() + "/dashboard.jsp?err=Insufficient+funds");
                }
            } else {
                resp.sendError(400, "Unknown action");
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendError(405);
    }
}
