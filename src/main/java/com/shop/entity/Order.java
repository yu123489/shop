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

    /** 状态中文名，页面直接显示 */
    public String getStatusText() {
        if (status == null) {
            return "";
        }
        switch (status) {
            case "unpaid":  return "未支付";
            case "paid":    return "已支付";
            case "shipped": return "已发货";
            case "done":    return "已完成";
            case "cancel":  return "已取消";
            default:        return status;
        }
    }

    /** 状态对应的样式类名，配合 css 的 badge-xxx */
    public String getStatusClass() {
        return status == null ? "" : "badge-" + status;
    }


    public void setStatus(String status) { this.status = status; }
    public String getCreateTime() { return createTime; }
    public void setCreateTime(String createTime) { this.createTime = createTime; }

    @Override
    public String toString() {
        return "Order{id=" + id + ", orderNo='" + orderNo + "', status='" + status + "'}";
    }
}
