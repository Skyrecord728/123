package com.example.myapplication.network;

import com.example.myapplication.bean.Banner;
import com.example.myapplication.bean.Category;
import com.example.myapplication.bean.Course;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    // 轮播图接口（后端需提供 /api/banners 路径）
    @GET("banners")
    Call<List<Banner>> getBanners();

    // 类别接口（后端需提供 /api/categories 路径）
    @GET("categories")
    Call<List<Category>> getCategories();

    // 推荐课程接口（后端需提供 /api/courses/recommend 路径）
    @GET("courses/recommend")
    Call<List<Course>> getRecommendCourses();
}