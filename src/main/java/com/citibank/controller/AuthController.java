package com.citibank.controller;

import com.citibank.dao.CustomerDao;
import com.citibank.dao.AmountDao;
import com.citibank.model.Customer;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "AuthController", urlPatterns = {"/auth"})
public class AuthController extends HttpServlet {
    private final CustomerDao customerDao = new CustomerDao();
    private final AmountDao amountDao = new AmountDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("register".equalsIgnoreCase(action)) {
                String name = req.getParameter("name");
                String email = req.getParameter("email");
                String password = req.getParameter("password");
                int id = customerDao.create(name, email, password);
                amountDao.ensureRow(id);
                req.getSession(true).setAttribute("userId", id);
                resp.sendRedirect(req.getContextPath() + "/dashboard.jsp");
            } else if ("login".equalsIgnoreCase(action)) {
                String email = req.getParameter("email");
                String password = req.getParameter("password");
                Customer c = customerDao.findByEmail(email);
                if (c != null && c.getPassword().equals(password)) {
                    req.getSession(true).setAttribute("userId", c.getId());
                    resp.sendRedirect(req.getContextPath() + "/dashboard.jsp");
                } else {
                    req.setAttribute("error", "Invalid credentials");
                    req.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(req, resp);
                }
            } else if ("logout".equalsIgnoreCase(action)) {
                HttpSession s = req.getSession(false);
                if (s != null) s.invalidate();
                resp.sendRedirect(req.getContextPath() + "/");
            } else {
                resp.sendError(400, "Unknown action");
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.sendRedirect(req.getContextPath() + "/");
    }
}
