package com.score.servlet;

import com.score.service.ScoreService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/score/stats")
public class StatsServlet extends HttpServlet {

    private final ScoreService service = new ScoreService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String course = req.getParameter("course");
        req.setAttribute("course", course == null ? "" : course);
        req.setAttribute("average", service.getClassAverage(course));
        req.setAttribute("passRate", service.getPassRate(course));
        req.setAttribute("total", service.count(course));
        req.getRequestDispatcher("/WEB-INF/views/stats.jsp").forward(req, resp);
    }
}
