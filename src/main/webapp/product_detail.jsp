<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>商品详情</title>
</head>
<body>
<h2>商品详情</h2>

<c:if test="${empty product}">
    <p>商品不存在</p>
    <a href="${pageContext.request.contextPath}/product?action=list">返回列表</a>
</c:if>

<c:if test="${not empty product}">
    <table border="1" cellpadding="8">
        <tr><th>商品ID</th><td>${product.id}</td></tr>
        <tr><th>商品名称</th><td>${product.name}</td></tr>
        <tr><th>分类</th><td>${product.categoryName}</td></tr>
        <tr><th>价格</th><td><fmt:formatNumber value="${product.price}" pattern="0.00"/></td></tr>
        <tr><th>库存</th><td>${product.stock}</td></tr>
        <tr><th>状态</th><td>${product.status == 1 ? '上架' : '下架'}</td></tr>
        <tr><th>描述</th><td>${product.description}</td></tr>
        <tr>
            <th>图片</th>
            <td>
                <c:if test="${not empty product.imageUrl}">
                    <img src="${pageContext.request.contextPath}/${product.imageUrl}" width="200" alt="商品图片">
                </c:if>
            </td>
        </tr>
    </table>

    <p>
        <a href="${pageContext.request.contextPath}/product?action=list">返回列表</a>
        <a href="${pageContext.request.contextPath}/cart?action=add&productId=${product.id}">加入购物车</a>
    </p>
</c:if>
</body>
</html>