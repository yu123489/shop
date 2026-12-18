<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head><title>订单详情</title></head>
<body>
<h3>订单详情</h3>
<a href="order?action=list">返回订单列表</a>

<p>订单号：${order.orderNo}</p>
<p>总金额：￥${order.totalAmount}</p>
<p>状态：${order.status}</p>
<p>下单时间：${order.createTime}</p>

<table border="1" cellspacing="0" cellpadding="5">
    <tr><th>商品名称</th><th>单价</th><th>数量</th><th>小计</th></tr>
    <c:forEach var="item" items="${items}">
        <tr>
            <td>${item.productName}</td>
            <td>￥${item.price}</td>
            <td>${item.quantity}</td>
            <td>￥${item.price * item.quantity}</td>
        </tr>
    </c:forEach>
</table>
</body>
</html>
