package com.example.myapplication.bean;

public class Course {
    private String imageUrl; // 课程封面图（网络地址）
    private String title; // 课程标题
    private String teacher; // 讲师
    private String difficulty; // 难度（简单/中等/较难/困难）
    private float score; // 评分（0-5）
    private String detailUrl; // 跳转路径（如course/101）

    public Course() {}

    public Course(String imageUrl, String title, String teacher, String difficulty, float score, String detailUrl) {
        this.imageUrl = imageUrl;
        this.title = title;
        this.teacher = teacher;
        this.difficulty = difficulty;
        this.score = score;
        this.detailUrl = detailUrl;
    }

    // Getter/Setter
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getTeacher() { return teacher; }
    public void setTeacher(String teacher) { this.teacher = teacher; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    public float getScore() { return score; }
    public void setScore(float score) { this.score = score; }
    public String getDetailUrl() { return detailUrl; }
    public void setDetailUrl(String detailUrl) { this.detailUrl = detailUrl; }
}