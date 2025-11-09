package com.example.myapplication.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.example.myapplication.BannerDetailActivity;
import com.example.myapplication.CategoryListActivity;
import com.example.myapplication.CourseDetailActivity;
import com.example.myapplication.R;
import com.example.myapplication.adapter.BannerAdapter;
import com.example.myapplication.adapter.CategoryAdapter;
import com.example.myapplication.adapter.CourseAdapter;
import com.example.myapplication.bean.Banner;
import com.example.myapplication.bean.Category;
import com.example.myapplication.bean.Course;
import com.example.myapplication.network.ApiService;
import com.example.myapplication.network.RetrofitClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class HomeFragment extends Fragment {
    // 轮播图相关
    private ViewPager2 vpBanner;
    private BannerAdapter bannerAdapter;
    private List<Banner> bannerList = new ArrayList<>();
    private Handler handler = new Handler(Looper.getMainLooper());
    private Timer timer;
    private int currentItem = 0;

    // 类别相关
    private RecyclerView rvCategory;
    private CategoryAdapter categoryAdapter;
    private List<Category> categoryList = new ArrayList<>();

    // 推荐课程相关
    private RecyclerView gvCourse;
    private CourseAdapter courseAdapter;
    private List<Course> courseList = new ArrayList<>();

    // 数据来源开关：true=网络请求（后端就绪），false=本地模拟（测试）
    private static final boolean USE_NETWORK_DATA = false; // 先默认用模拟数据，避免后端问题

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        initViews(view); // 初始化控件
        loadBannerData(); // 加载轮播图
        loadCategoryData(); // 加载类别
        loadCourseData(); // 加载推荐课程
        return view;
    }

    // 初始化控件（确保布局管理器和ID匹配）
    private void initViews(View view) {
        // 轮播图
        vpBanner = view.findViewById(R.id.vp_banner);
        vpBanner.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL); // 水平方向

        // 类别RecyclerView（横向滚动）
        rvCategory = view.findViewById(R.id.rv_category);
        rvCategory.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));

        // 推荐课程RecyclerView（2列网格）
        gvCourse = view.findViewById(R.id.gv_course);
        gvCourse.setLayoutManager(new GridLayoutManager(getContext(), 2));
    }

    // 1. 加载轮播图（自动轮播+点击跳转）
    private void loadBannerData() {
        if (USE_NETWORK_DATA) {
            ApiService apiService = RetrofitClient.getInstance().getApiService();
            apiService.getBanners().enqueue(new Callback<List<Banner>>() {
                @Override
                public void onResponse(Call<List<Banner>> call, Response<List<Banner>> response) {
                    if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                        bannerList = response.body();
                        setupBannerAdapter();
                    } else {
                        Toast.makeText(getContext(), "轮播图数据加载失败，使用模拟数据", Toast.LENGTH_SHORT).show();
                        loadMockBannerData();
                    }
                }

                @Override
                public void onFailure(Call<List<Banner>> call, Throwable t) {
                    t.printStackTrace();
                    Toast.makeText(getContext(), "轮播图网络错误，使用模拟数据", Toast.LENGTH_SHORT).show();
                    loadMockBannerData();
                }
            });
        } else {
            loadMockBannerData(); // 优先使用模拟数据，避免后端依赖
        }
    }

    // 轮播图模拟数据（网络图片，无需后端）
    private void loadMockBannerData() {
        bannerList.clear();
        bannerList.add(new Banner("https://picsum.photos/600/300?random=1", "course/101"));
        bannerList.add(new Banner("https://picsum.photos/600/300?random=2", "course/102"));
        bannerList.add(new Banner("https://picsum.photos/600/300?random=3", "course/103"));
        setupBannerAdapter();
    }

    // 绑定轮播图适配器+启动自动轮播
    private void setupBannerAdapter() {
        bannerAdapter = new BannerAdapter(bannerList, detailUrl -> {
            Intent intent = new Intent(getContext(), BannerDetailActivity.class);
            intent.putExtra("DETAIL_URL", RetrofitClient.BASE_URL + detailUrl);
            startActivity(intent);
        });
        vpBanner.setAdapter(bannerAdapter);

        // 页码监听
        vpBanner.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                currentItem = position;
            }
        });

        // 3秒自动轮播
        startBannerLoop();
    }

    // 启动轮播定时器
    private void startBannerLoop() {
        if (timer != null) timer.cancel();
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                handler.post(() -> {
                    currentItem = (currentItem + 1) % bannerList.size();
                    vpBanner.setCurrentItem(currentItem, true); // 平滑滚动
                });
            }
        }, 3000, 3000);
    }

    // 2. 加载类别图标（后端找不到图标时，用本地通用图标替代）
    private void loadCategoryData() {
        if (USE_NETWORK_DATA) {
            ApiService apiService = RetrofitClient.getInstance().getApiService();
            apiService.getCategories().enqueue(new Callback<List<Category>>() {
                @Override
                public void onResponse(Call<List<Category>> call, Response<List<Category>> response) {
                    if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                        categoryList = response.body();
                        // 后端返回的图标可能不存在，替换为本地通用图标
                        for (Category category : categoryList) {
                            // 检查后端返回的iconRes是否有效，无效则替换为默认图标
                            if (category.getIconRes() == 0 || getResources().getIdentifier("drawable/" + category.getIconRes(), null, getContext().getPackageName()) == 0) {
                                category.setIconRes(getCategoryDefaultIcon(category.getName())); // 动态匹配通用图标
                            }
                        }
                        setupCategoryAdapter();
                    } else {
                        Toast.makeText(getContext(), "类别数据加载失败，使用模拟数据", Toast.LENGTH_SHORT).show();
                        loadMockCategoryData();
                    }
                }

                @Override
                public void onFailure(Call<List<Category>> call, Throwable t) {
                    t.printStackTrace();
                    Toast.makeText(getContext(), "类别网络错误，使用模拟数据", Toast.LENGTH_SHORT).show();
                    loadMockCategoryData();
                }
            });
        } else {
            loadMockCategoryData(); // 优先使用模拟数据
        }
    }

    // 类别模拟数据（使用本地通用图标，无需后端）
    private void loadMockCategoryData() {
        categoryList.clear();
        // 用系统通用图标替代，避免手动生成矢量图的麻烦
        categoryList.add(new Category(R.drawable.ic_code, "前端开发", "category/frontend")); // 代码图标
        categoryList.add(new Category(R.drawable.ic_database, "后端开发", "category/backend")); // 数据库图标
        categoryList.add(new Category(R.drawable.ic_phone_android, "移动开发", "category/mobile")); // 手机图标
        categoryList.add(new Category(R.drawable.ic_brightness_high, "人工智能", "category/ai")); // 智能图标
        setupCategoryAdapter();
    }

    // 绑定类别适配器
    private void setupCategoryAdapter() {
        categoryAdapter = new CategoryAdapter(categoryList, listUrl -> {
            Intent intent = new Intent(getContext(), CategoryListActivity.class);
            intent.putExtra("LIST_URL", RetrofitClient.BASE_URL + listUrl);
            startActivity(intent);
        });
        rvCategory.setAdapter(categoryAdapter);
    }

    // 3. 加载推荐课程
    private void loadCourseData() {
        if (USE_NETWORK_DATA) {
            ApiService apiService = RetrofitClient.getInstance().getApiService();
            apiService.getRecommendCourses().enqueue(new Callback<List<Course>>() {
                @Override
                public void onResponse(Call<List<Course>> call, Response<List<Course>> response) {
                    if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                        courseList = response.body();
                        setupCourseAdapter();
                    } else {
                        Toast.makeText(getContext(), "推荐课程加载失败，使用模拟数据", Toast.LENGTH_SHORT).show();
                        loadMockCourseData();
                    }
                }

                @Override
                public void onFailure(Call<List<Course>> call, Throwable t) {
                    t.printStackTrace();
                    Toast.makeText(getContext(), "课程网络错误，使用模拟数据", Toast.LENGTH_SHORT).show();
                    loadMockCourseData();
                }
            });
        } else {
            loadMockCourseData(); // 优先使用模拟数据
        }
    }

    // 推荐课程模拟数据
    private void loadMockCourseData() {
        courseList.clear();
        courseList.add(new Course(
                "https://picsum.photos/300/200?random=101",
                "Android从入门到精通",
                "张教授",
                "中等",
                4.8f,
                "course/101"
        ));
        courseList.add(new Course(
                "https://picsum.photos/300/200?random=102",
                "Python数据分析实战",
                "李老师",
                "较难",
                4.9f,
                "course/102"
        ));
        courseList.add(new Course(
                "https://picsum.photos/300/200?random=103",
                "Java架构设计",
                "王讲师",
                "困难",
                4.7f,
                "course/103"
        ));
        courseList.add(new Course(
                "https://picsum.photos/300/200?random=104",
                "UI设计全流程",
                "刘设计师",
                "简单",
                4.6f,
                "course/104"
        ));
        setupCourseAdapter();
    }

    // 绑定课程适配器
    private void setupCourseAdapter() {
        courseAdapter = new CourseAdapter(courseList, detailUrl -> {
            Intent intent = new Intent(getContext(), CourseDetailActivity.class);
            intent.putExtra("DETAIL_URL", RetrofitClient.BASE_URL + detailUrl);
            startActivity(intent);
        });
        gvCourse.setAdapter(courseAdapter);
    }

    // 辅助方法：根据类别名称返回默认通用图标（后端图标找不到时用）
    private int getCategoryDefaultIcon(String categoryName) {
        if (categoryName.contains("前端")) {
            return R.drawable.ic_code; // 代码图标
        } else if (categoryName.contains("后端")) {
            return R.drawable.ic_database; // 数据库图标
        } else if (categoryName.contains("移动")) {
            return R.drawable.ic_phone_android; // 手机图标
        } else if (categoryName.contains("人工") || categoryName.contains("AI")) {
            return R.drawable.ic_brightness_high; // 智能图标
        } else {
            return R.drawable.ic_launcher_foreground; // 应用默认图标
        }
    }

    // 生命周期管理：销毁时停止轮播，避免内存泄漏
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
        handler.removeCallbacksAndMessages(null);
    }
}