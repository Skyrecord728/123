package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CourseDetailActivity extends AppCompatActivity {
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

        // 获取课程详情URL
        String detailUrl = getIntent().getStringExtra("DETAIL_URL");

        // TODO：后续对接后端，根据detailUrl请求真实课程详情
        // 临时模拟数据
        tvCourseTitle.setText("Python数据分析实战");
        tvCourseTeacher.setText("讲师：李老师");
        tvCourseDifficulty.setText("难度：较难");
        tvCourseScore.setText("评分：4.9");
        tvCourseDesc.setText("讲解NumPy、Pandas数据处理，Matplotlib可视化，以及实战项目案例分析。");
    }
}