package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BannerDetailActivity extends AppCompatActivity {
    private TextView tvCourseTitle;
    private TextView tvCourseTeacher;
    private TextView tvCourseDifficulty;
    private TextView tvCourseScore;
    private TextView tvCourseDesc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_detail);

        // 初始化控件
        tvCourseTitle = findViewById(R.id.tv_course_title);
        tvCourseTeacher = findViewById(R.id.tv_course_teacher);
        tvCourseDifficulty = findViewById(R.id.tv_course_difficulty);
        tvCourseScore = findViewById(R.id.tv_course_score);
        tvCourseDesc = findViewById(R.id.tv_course_desc);

        // 获取详情URL（本地后端地址）
        String detailUrl = getIntent().getStringExtra("DETAIL_URL");

        // TODO：后续对接后端，根据detailUrl请求真实课程详情
        // 临时模拟数据
        tvCourseTitle.setText("Android从入门到精通");
        tvCourseTeacher.setText("讲师：张教授");
        tvCourseDifficulty.setText("难度：中等");
        tvCourseScore.setText("评分：4.8");
        tvCourseDesc.setText("涵盖UI布局、网络请求、数据存储、组件通信等核心知识点，适合零基础学习者入门。");
    }
}