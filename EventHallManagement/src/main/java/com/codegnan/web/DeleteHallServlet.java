package com.codegnan.web;



import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import com.codegnan.dao.EventHallDAO;

public class DeleteHallServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int hallId = Integer.parseInt(req.getParameter("hallId"));

        try {
            EventHallDAO dao = new EventHallDAO();
            dao.deleteHall(hallId);

            req.getRequestDispatcher("adminDashboard.jsp")
               .forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
