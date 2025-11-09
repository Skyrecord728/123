package com.example.myapplication;

import android.os.Bundle;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.example.myapplication.fragment.HomeFragment;
import com.example.myapplication.fragment.CategoryFragment;
import com.example.myapplication.fragment.CourseFragment;

public class MainActivity extends AppCompatActivity {
    private BottomNavigationView bottomNavigationView;
    private Fragment currentFragment;
    private FragmentManager fragmentManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigationView = findViewById(R.id.bottom_navigation);
        fragmentManager = getSupportFragmentManager();

        // 初始加载首页
        replaceFragment(new HomeFragment());

        // 底部导航切换
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                replaceFragment(new HomeFragment());
                return true;
            } else if (itemId == R.id.nav_category) {
                replaceFragment(new CategoryFragment());
                return true;
            } else if (itemId == R.id.nav_course) {
                replaceFragment(new CourseFragment());
                return true;
            }
            return false;
        });
    }

    // 替换Fragment（优化：hide/show避免重复创建）
    private void replaceFragment(Fragment fragment) {
        if (currentFragment != fragment) {
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            if (currentFragment != null) {
                transaction.hide(currentFragment);
            }
            if (!fragment.isAdded()) {
                transaction.add(R.id.fragment_container, fragment);
            } else {
                transaction.show(fragment);
            }
            transaction.commit();
            currentFragment = fragment;
        }
    }
}