package com.score.dao;

import com.score.model.Score;
import com.score.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ScoreDao {

    public List<Score> findAll(String course) {
        List<Score> list = new ArrayList<Score>();
        StringBuilder sql = new StringBuilder(
                "SELECT id, student_no, course, score, modify_by, update_time FROM score");
        if (course != null) {
            sql.append(" WHERE course = ?");
        }
        sql.append(" ORDER BY id DESC");
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            if (course != null) {
                ps.setString(1, course);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(map(rs));
                }
            }
        } catch (SQLException e) {
            throw new DaoException("查询成绩列表失败", e);
        }
        return list;
    }

    public int insert(Score score, String operator) {
        String sql = "INSERT INTO score(student_no, course, score, modify_by, update_time)"
                + " VALUES(?,?,?,?,NOW())";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, score.getStudentNo());
            ps.setString(2, score.getCourse());
            ps.setDouble(3, score.getScore());
            ps.setString(4, operator);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException("新增成绩失败", e);
        }
    }

    public int update(long id, double score, String operator) {
        String sql = "UPDATE score SET score = ?, modify_by = ?, update_time = NOW() WHERE id = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, score);
            ps.setString(2, operator);
            ps.setLong(3, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException("修改成绩失败", e);
        }
    }

    public double average(String course) {
        return queryDouble("SELECT AVG(score) FROM score", course);
    }

    public double passRate(String course) {
        return queryDouble("SELECT SUM(CASE WHEN score >= 60 THEN 1 ELSE 0 END) * 1.0"
                + " / COUNT(*) FROM score", course);
    }

    public int count(String course) {
        return (int) queryDouble("SELECT COUNT(*) FROM score", course);
    }

    private double queryDouble(String base, String course) {
        String sql = course == null ? base : base + " WHERE course = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (course != null) {
                ps.setString(1, course);
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    double v = rs.getDouble(1);
                    return rs.wasNull() ? 0.0 : v;
                }
            }
        } catch (SQLException e) {
            throw new DaoException("统计成绩失败", e);
        }
        return 0.0;
    }

    private Score map(ResultSet rs) throws SQLException {
        Score s = new Score(rs.getLong("id"), rs.getString("student_no"),
                rs.getString("course"), rs.getDouble("score"));
        s.setModifyBy(rs.getString("modify_by"));
        s.setUpdateTime(rs.getTimestamp("update_time"));
        return s;
    }
}
