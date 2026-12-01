package com.score.servlet;

import com.score.dao.ScoreDao;
import com.score.entity.Score;
import com.score.entity.SubjectStat;
import com.score.service.ScoreService;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;

/**
 * 实验2 的数据层验收 Servlet：直接调用 DAO，把 score 表的内容和按科目统计打印成 HTML。
 * <p>本实验还没有登录、没有 JSP 视图，目的只是证明 DBUtil → DAO → 数据库这条链路通了。</p>
 */
public class ScoreListServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ScoreDao scoreDao = new ScoreDao();
    private final ScoreService scoreService = new ScoreService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html><html lang=\"zh-CN\"><head><meta charset=\"UTF-8\">"
                + "<title>成绩数据层自检</title><style>"
                + "body{font-family:'Microsoft YaHei',sans-serif;background:#eef2f7;padding:30px;}"
                + "table{border-collapse:collapse;background:#fff;margin:12px 0;}"
                + "th,td{border:1px solid #dbe4f0;padding:8px 14px;font-size:14px;}"
                + "th{background:#f2f6fb;}h2{color:#1e3c72;font-size:18px;}"
                + "</style></head><body>");
        out.println("<h2>score_management 数据层自检</h2>");
        try {
            List<Score> scores = scoreDao.findAll();
            out.println("<p>score 表记录数：" + scores.size() + " 条</p>");
            out.println("<table><tr><th>编号</th><th>学生</th><th>科目</th><th>分数</th><th>考试日期</th></tr>");
            for (Score s : scores) {
                out.println("<tr><td>" + s.getId() + "</td><td>" + s.getStudentName()
                        + "</td><td>" + s.getSubject() + "</td><td>" + s.getScore()
                        + "</td><td>" + s.getExamDate() + "</td></tr>");
            }
            out.println("</table>");
            out.println("<h2>按科目统计（Java 计算，不是 SQL 聚合）</h2>");
            out.println("<table><tr><th>科目</th><th>人数</th><th>平均分</th><th>及格率</th></tr>");
            for (SubjectStat st : scoreService.buildSubjectStats(scores)) {
                out.println("<tr><td>" + st.getSubject() + "</td><td>" + st.getCount()
                        + "</td><td>" + String.format("%.2f", st.getAverage())
                        + "</td><td>" + String.format("%.2f", st.getPassRate()) + "%</td></tr>");
            }
            out.println("</table>");
        } catch (SQLException e) {
            out.println("<p style=\"color:#c53030\">查询失败：" + e.getMessage() + "</p>");
            out.println("<p>请检查 MySQL 是否启动、score_management 是否已导入、db.properties 账号是否正确。</p>");
        }
        out.println("</body></html>");
    }
}
