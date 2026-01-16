package com.codegnan.web;


import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.codegnan.dao.BookingDAO;

public class CancelBookingServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int bookingId = Integer.parseInt(req.getParameter("bookingId"));

        try {
            BookingDAO dao = new BookingDAO();
            dao.cancelBooking(bookingId);

            req.getRequestDispatcher("manageBookings.jsp")
               .forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
