package com.network.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // Hardcoded credentials for demonstration purposes
    private static final String ADMIN_USER = "admin";
    private static final String ADMIN_PASS = "password";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // If they just hit the /login endpoint, redirect to the HTML form
        resp.sendRedirect("login.html");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if (ADMIN_USER.equals(user) && ADMIN_PASS.equals(pass)) {
            // Authentication successful
            HttpSession session = req.getSession(true);
            session.setAttribute("user", user);
            
            // Redirect to the main application page
            resp.sendRedirect("index.html");
        } else {
            // Authentication failed
            resp.sendRedirect("login.html?error=true");
        }
    }
}
