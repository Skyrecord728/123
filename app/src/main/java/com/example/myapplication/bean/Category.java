package com.example.myapplication.bean;

public class Category {
    private int iconRes; // 本地图标资源ID（如R.drawable.ic_frontend）
    private String name; // 类别名称（如“前端开发”）
    private String listUrl; // 跳转路径（如category/frontend）

    public Category() {}

    public Category(int iconRes, String name, String listUrl) {
        this.iconRes = iconRes;
        this.name = name;
        this.listUrl = listUrl;
    }

    // Getter/Setter
    public int getIconRes() { return iconRes; }
    public void setIconRes(int iconRes) { this.iconRes = iconRes; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getListUrl() { return listUrl; }
    public void setListUrl(String listUrl) { this.listUrl = listUrl; }
}