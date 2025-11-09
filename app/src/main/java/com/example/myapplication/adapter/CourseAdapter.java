package com.example.myapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.myapplication.R;
import com.example.myapplication.bean.Course;
import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {
    private List<Course> courseList;
    private OnCourseClickListener listener;

    public CourseAdapter(List<Course> courseList, OnCourseClickListener listener) {
        this.courseList = courseList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courseList.get(position);
        // 加载课程封面图
        Glide.with(holder.itemView.getContext())
                .load(course.getImageUrl())
                .placeholder(R.drawable.ic_launcher_foreground)
                .error(R.drawable.ic_error)
                .centerCrop()
                .into(holder.ivCourse);

        // 设置课程信息
        holder.tvTitle.setText(course.getTitle());
        holder.tvTeacher.setText("讲师：" + course.getTeacher());
        holder.tvDifficulty.setText("难度：" + course.getDifficulty());
        holder.ratingBar.setRating(course.getScore()); // 评分星星

        // 点击事件
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onCourseClick(course.getDetailUrl());
            }
        });
    }

    @Override
    public int getItemCount() {
        return courseList == null ? 0 : courseList.size();
    }

    static class CourseViewHolder extends RecyclerView.ViewHolder {
        ImageView ivCourse;
        TextView tvTitle;
        TextView tvTeacher;
        TextView tvDifficulty;
        RatingBar ratingBar;

        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            ivCourse = itemView.findViewById(R.id.iv_course);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvTeacher = itemView.findViewById(R.id.tv_teacher);
            tvDifficulty = itemView.findViewById(R.id.tv_difficulty);
            ratingBar = itemView.findViewById(R.id.rating_bar);
        }
    }

    public interface OnCourseClickListener {
        void onCourseClick(String detailUrl);
    }
}