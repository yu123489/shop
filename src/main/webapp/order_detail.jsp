<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>订单详情</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
</head>
<body>
<% request.setAttribute("activeMenu", "order"); %>
<%@ include file="common/header.jsp" %>
<div class="layout">
    <%@ include file="common/sidebar.jsp" %>
    <div class="content">
        <h3>订单详情</h3>
        <p><a href="order?action=list">返回订单列表</a></p>

        <div class="card">
            <p>订单号：${order.orderNo}</p>
            <p>总金额：￥${order.totalAmount}</p>
            <p>状态：<span class="badge ${order.statusClass}">${order.statusText}</span></p>
            <p>下单时间：${order.createTime}</p>

        </div>

        <table class="table">
            <tr><th>商品名称</th><th>单价</th><th>数量</th><th>小计</th></tr>
            <c:forEach var="item" items="${items}">
                <tr>
                    <td>${item.productName}</td>
                    <td>￥${item.price}</td>
                    <td>${item.quantity}</td>
                    <td>￥${item.price * item.quantity}</td>
                </tr>
            </c:forEach>
            <tr>
                <td colspan="3" style="text-align:right"><strong>合计</strong></td>
                <td><strong>￥${order.totalAmount}</strong></td>
            </tr>

        </table>
    </div>
</div>
</body>
</html>
