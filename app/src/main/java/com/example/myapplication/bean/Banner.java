package com.example.myapplication.bean;

public class Banner {
    private String imageUrl; // 轮播图网络地址（如https://xxx.com/banner1.jpg）
    private String detailUrl; // 跳转路径（如course/101）

    public Banner() {} // Gson解析必需

    public Banner(String imageUrl, String detailUrl) {
        this.imageUrl = imageUrl;
        this.detailUrl = detailUrl;
    }

    // Getter/Setter
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getDetailUrl() { return detailUrl; }
    public void setDetailUrl(String detailUrl) { this.detailUrl = detailUrl; }
}