package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CategoryListActivity extends AppCompatActivity {
    private TextView tvCategoryTitle;
    private TextView tvCourseList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_list);

        tvCategoryTitle = findViewById(R.id.tv_category_title);
        tvCourseList = findViewById(R.id.tv_course_list);

        // 获取类别列表URL
        String listUrl = getIntent().getStringExtra("LIST_URL");

        // TODO：后续对接后端，根据listUrl请求该类别下的所有课程
        // 临时模拟数据
        tvCategoryTitle.setText("前端开发课程列表");
        tvCourseList.setText("1. HTML5+CSS3基础\n2. JavaScript高级编程\n3. Vue3实战项目\n4. React全家桶教程");
    }
}