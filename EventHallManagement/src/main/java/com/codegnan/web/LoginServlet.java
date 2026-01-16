package com.codegnan.web;


import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.codegnan.dao.UserDAO;
import com.codegnan.model.User;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            UserDAO dao = new UserDAO();
            User user = dao.login(email, password);

            if (user != null) {
                HttpSession session = req.getSession();
                session.setAttribute("userId", user.getUserId());
                session.setAttribute("role", user.getRole());

                if (user.getRole().equals("admin")) {
                    req.getRequestDispatcher("adminDashboard.jsp")
                       .forward(req, res);
                } else {
                    req.getRequestDispatcher("customerDashboard.jsp")
                       .forward(req, res);
                }
            } else {
                req.getRequestDispatcher("login.jsp")
                   .forward(req, res);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
