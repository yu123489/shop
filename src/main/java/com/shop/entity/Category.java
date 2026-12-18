package com.shop.entity;

public class Category {
    private Integer id;
    private String name;        // 分类名称
    private Integer sortOrder;  // 排序号，越小越靠前
    private String createTime;  // 创建时间

    public Category() { }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
    public String getCreateTime() { return createTime; }
    public void setCreateTime(String createTime) { this.createTime = createTime; }
}
