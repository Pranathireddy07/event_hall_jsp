package com.codegnan.web;


import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.codegnan.dao.EventHallDAO;

public class AddHallServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("hallName");
        int capacity = Integer.parseInt(req.getParameter("capacity"));
        double price = Double.parseDouble(req.getParameter("price"));

        try {
            EventHallDAO dao = new EventHallDAO();
            dao.addHall(name, capacity, price);

            req.getRequestDispatcher("adminDashboard.jsp")
               .forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
