package com.score.model;

import java.sql.Timestamp;

public class Score {
    private long id;
    private String studentNo;
    private String course;
    private double score;
    private String modifyBy;
    private Timestamp updateTime;

    public Score() {
    }

    public Score(long id, String studentNo, String course, double score) {
        this.id = id;
        this.studentNo = studentNo;
        this.course = course;
        this.score = score;
    }

    public Score(long id, String studentNo, String course, double score,
                 String modifyBy, Timestamp updateTime) {
        this(id, studentNo, course, score);
        this.modifyBy = modifyBy;
        this.updateTime = updateTime;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getStudentNo() {
        return studentNo;
    }

    public void setStudentNo(String studentNo) {
        this.studentNo = studentNo;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getModifyBy() {
        return modifyBy;
    }

    public void setModifyBy(String modifyBy) {
        this.modifyBy = modifyBy;
    }

    public Timestamp getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Timestamp updateTime) {
        this.updateTime = updateTime;
    }

    /** 供页面直接输出，避免 JSP 层再做日期格式化 */
    public String getUpdateTimeText() {
        if (updateTime == null) {
            return "";
        }
        return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(updateTime);
    }
}
