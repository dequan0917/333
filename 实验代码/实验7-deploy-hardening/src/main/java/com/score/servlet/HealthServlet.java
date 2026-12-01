package com.score.servlet;

import com.score.util.DBUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/health")
public class HealthServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        boolean dbUp;
        try (Connection conn = DBUtil.getConnection()) {
            dbUp = conn != null;
        } catch (SQLException e) {
            dbUp = false;
        }

        String time = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX").format(new Date());
        String body = "{\"status\":\"" + (dbUp ? "UP" : "DOWN") + "\","
                + "\"db\":\"" + (dbUp ? "UP" : "DOWN") + "\","
                + "\"app\":\"score-management\","
                + "\"version\":\"1.1\","
                + "\"time\":\"" + time + "\"}";

        resp.setContentType("application/json;charset=UTF-8");
        resp.setStatus(dbUp ? HttpServletResponse.SC_OK : HttpServletResponse.SC_SERVICE_UNAVAILABLE);
        resp.getWriter().write(body);
    }
}
