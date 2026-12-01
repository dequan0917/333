package com.score.model;

public class Score {
    private long id;
    private String studentNo;
    private String course;
    private double score;

    public Score() {
    }

    public Score(long id, String studentNo, String course, double score) {
        this.id = id;
        this.studentNo = studentNo;
        this.course = course;
        this.score = score;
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
}
