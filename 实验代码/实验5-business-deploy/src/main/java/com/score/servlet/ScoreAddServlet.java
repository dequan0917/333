package com.score.servlet;

import com.score.model.User;
import com.score.service.BizException;
import com.score.service.ScoreService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/score/add")
public class ScoreAddServlet extends HttpServlet {

    private final ScoreService service = new ScoreService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            double score = Double.parseDouble(req.getParameter("score"));
            service.addScore(req.getParameter("studentNo"), req.getParameter("course"),
                    score, operator(req));
            resp.sendRedirect(req.getContextPath() + "/score/list");
        } catch (NumberFormatException e) {
            fail(req, resp, "成绩必须是数字");
        } catch (BizException e) {
            fail(req, resp, e.getMessage());
        }
    }

    private String operator(HttpServletRequest req) {
        User user = (User) req.getSession().getAttribute("loginUser");
        return user == null ? "teacher" : user.getRealName();
    }

    private void fail(HttpServletRequest req, HttpServletResponse resp, String message)
            throws ServletException, IOException {
        req.setAttribute("msg", message);
        req.setAttribute("back", req.getContextPath() + "/score/list");
        req.getRequestDispatcher("/WEB-INF/views/error.jsp").forward(req, resp);
    }
}
