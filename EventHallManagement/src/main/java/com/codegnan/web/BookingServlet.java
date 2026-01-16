package com.codegnan.web;


import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import com.codegnan.dao.BookingDAO;

public class BookingServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int hallId = Integer.parseInt(req.getParameter("hallId"));
        Date date = Date.valueOf(req.getParameter("eventDate"));

        HttpSession session = req.getSession();
        int userId = (int) session.getAttribute("userId");

        try {
            BookingDAO dao = new BookingDAO();
            dao.bookHall(userId, hallId, date);

            req.getRequestDispatcher("customerDashboard.jsp")
               .forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

