package com.shop.entity;

import java.io.Serializable;
import java.math.BigDecimal;

public class Order implements Serializable {
    private Integer id;
    private String orderNo;        // 订单编号
    private Integer userId;        // 下单用户
    private BigDecimal totalAmount;// 订单总金额
    private String status;         // unpaid/paid/shipped/done/cancel
    private String createTime;     // 下单时间

    public Order() { }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getCreateTime() { return createTime; }
    public void setCreateTime(String createTime) { this.createTime = createTime; }

    @Override
    public String toString() {
        return "Order{id=" + id + ", orderNo='" + orderNo + "', status='" + status + "'}";
    }
}
