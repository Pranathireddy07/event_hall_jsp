package com.codegnan.web;


import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import com.codegnan.dao.EventHallDAO;
import com.codegnan.model.EventHall;

public class FetchHallServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        try {
            EventHallDAO dao = new EventHallDAO();
            List<EventHall> halls = dao.getAllHalls();

            req.setAttribute("hallList", halls);
            req.getRequestDispatcher("viewHalls.jsp")
               .forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

