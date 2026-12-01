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

    public List<Score> findAll() {
        List<Score> list = new ArrayList<Score>();
        String sql = "SELECT id, student_no, course, score FROM score ORDER BY id DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Score(rs.getLong("id"), rs.getString("student_no"),
                        rs.getString("course"), rs.getDouble("score")));
            }
        } catch (SQLException e) {
            throw new DaoException("查询成绩列表失败", e);
        }
        return list;
    }

    public int insert(Score score) {
        String sql = "INSERT INTO score(student_no, course, score) VALUES(?,?,?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, score.getStudentNo());
            ps.setString(2, score.getCourse());
            ps.setDouble(3, score.getScore());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new DaoException("新增成绩失败", e);
        }
    }
}
