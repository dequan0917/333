package com.score.service;

import com.score.dao.ScoreDao;
import com.score.model.Score;

import java.util.List;

public class ScoreService {

    private final ScoreDao dao = new ScoreDao();

    public List<Score> list(String course) {
        return dao.findAll(normalize(course));
    }

    public void addScore(String studentNo, String course, double score, String operator) {
        if (studentNo == null || studentNo.trim().isEmpty()) {
            throw new BizException("学号不能为空");
        }
        if (course == null || course.trim().isEmpty()) {
            throw new BizException("课程不能为空");
        }
        checkScore(score);
        dao.insert(new Score(0L, studentNo.trim(), course.trim(), score), operator);
    }

    public void updateScore(long id, double score, String operator) {
        if (id <= 0) {
            throw new BizException("成绩记录不存在");
        }
        checkScore(score);
        if (operator == null || operator.trim().isEmpty()) {
            throw new BizException("修改人不能为空");
        }
        if (dao.update(id, score, operator.trim()) == 0) {
            throw new BizException("成绩记录不存在，修改失败");
        }
    }

    public double getClassAverage(String course) {
        return dao.average(normalize(course));
    }

    public double getPassRate(String course) {
        return dao.passRate(normalize(course));
    }

    public int count(String course) {
        return dao.count(normalize(course));
    }

    private void checkScore(double score) {
        if (score < 0 || score > 100) {
            throw new BizException("成绩必须在 0—100 之间");
        }
    }

    private String normalize(String course) {
        return (course == null || course.trim().isEmpty()) ? null : course.trim();
    }
}
