package com.score.service;

import com.score.dao.ScoreDao;
import com.score.model.Score;

import java.util.List;

public class ScoreService {

    private final ScoreDao dao = new ScoreDao();

    public List<Score> list() {
        return dao.findAll();
    }

    public void addScore(String studentNo, String course, double score) {
        if (studentNo == null || studentNo.trim().isEmpty()) {
            throw new BizException("学号不能为空");
        }
        if (course == null || course.trim().isEmpty()) {
            throw new BizException("课程不能为空");
        }
        if (score < 0 || score > 100) {
            throw new BizException("成绩必须在 0—100 之间");
        }
        dao.insert(new Score(0L, studentNo.trim(), course.trim(), score));
    }
}
