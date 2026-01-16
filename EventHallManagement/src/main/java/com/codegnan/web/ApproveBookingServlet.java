package com.codegnan.web;


import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.codegnan.dao.BookingDAO;

public class ApproveBookingServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int bookingId = Integer.parseInt(req.getParameter("bookingId"));
        int hallId = Integer.parseInt(req.getParameter("hallId"));

        try {
            BookingDAO dao = new BookingDAO();
            dao.approveBooking(bookingId, hallId);

            req.getRequestDispatcher("manageBookings.jsp")
               .forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

