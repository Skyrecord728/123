package com.example.myapplication.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {
    // 你的电脑本地IP：192.168.158.100，后端端口默认8080，接口前缀api（需与后端一致）
    public static final String BASE_URL = "http://192.168.158.100:8080/api/";

    private static RetrofitClient instance;
    private ApiService apiService;

    // 单例模式（线程安全）
    private RetrofitClient() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL) // 本地后端地址
                .addConverterFactory(GsonConverterFactory.create()) // Gson解析JSON
                .build();
        apiService = retrofit.create(ApiService.class);
    }

    public static synchronized RetrofitClient getInstance() {
        if (instance == null) {
            instance = new RetrofitClient();
        }
        return instance;
    }

    public ApiService getApiService() {
        return apiService;
    }
}