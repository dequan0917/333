package com.score.servlet;

import com.score.service.ScoreService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/score/list")
public class ScoreListServlet extends HttpServlet {

    private final ScoreService service = new ScoreService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String course = req.getParameter("course");
        req.setAttribute("scores", service.list(course));
        req.setAttribute("course", course == null ? "" : course);
        req.getRequestDispatcher("/WEB-INF/views/list.jsp").forward(req, resp);
    }
}
