<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>商品列表 - 鲸选好物</title>
</head>
<body>

<h2>商品列表</h2>

<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>

<form action="${pageContext.request.contextPath}/product" method="get">
    <input type="hidden" name="action" value="list">
    分类ID：<input type="text" name="categoryId" value="${categoryId}">
    关键词：<input type="text" name="keyword" value="${keyword}">
    <button type="submit">搜索</button>
</form>

<c:if test="${sessionScope.loginUser != null && sessionScope.loginUser.role == 'admin'}">
    <a href="${pageContext.request.contextPath}/product?action=toAdd">新增商品</a>
</c:if>

<table border="1" cellpadding="8" cellspacing="0" width="100%">
    <tr>
        <th>ID</th>
        <th>图片</th>
        <th>商品名称</th>
        <th>分类</th>
        <th>价格</th>
        <th>库存</th>
        <th>状态</th>
        <th>操作</th>
    </tr>
    <c:forEach items="${products}" var="p">
        <tr>
            <td>${p.id}</td>
            <td>
                <c:if test="${not empty p.imageUrl}">
                    <img src="${pageContext.request.contextPath}/${p.imageUrl}" width="60" height="60" alt="商品图片">
                </c:if>
            </td>
            <td>${p.name}</td>
            <td>${p.categoryName}</td>
            <td><fmt:formatNumber value="${p.price}" pattern="0.00"/></td>
            <td>${p.stock}</td>
            <td>${p.status == 1 ? '上架' : '下架'}</td>
            <td>
                <a href="${pageContext.request.contextPath}/product?action=detail&id=${p.id}">详情</a>

                <c:if test="${sessionScope.loginUser != null && sessionScope.loginUser.role == 'admin'}">
                    <a href="${pageContext.request.contextPath}/product?action=toEdit&id=${p.id}">修改</a>

                    <form action="${pageContext.request.contextPath}/product" method="post" style="display:inline"
                          onsubmit="return confirm('确认删除该商品？')">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="${p.id}">
                        <button type="submit">删除</button>
                    </form>

                    <form action="${pageContext.request.contextPath}/product" method="post" style="display:inline">
                        <input type="hidden" name="action" value="changeStatus">
                        <input type="hidden" name="id" value="${p.id}">
                        <input type="hidden" name="status" value="${p.status == 1 ? 0 : 1}">
                        <button type="submit">${p.status == 1 ? '下架' : '上架'}</button>
                    </form>
                </c:if>
            </td>
        </tr>
    </c:forEach>
</table>

<p>
    共 ${total} 条，第 ${page}/${totalPages == 0 ? 1 : totalPages} 页
    <c:if test="${page > 1}">
        <a href="${pageContext.request.contextPath}/product?action=list&page=${page - 1}&pageSize=${pageSize}&categoryId=${categoryId}&keyword=${keyword}">上一页</a>
    </c:if>
    <c:if test="${page < totalPages}">
        <a href="${pageContext.request.contextPath}/product?action=list&page=${page + 1}&pageSize=${pageSize}&categoryId=${categoryId}&keyword=${keyword}">下一页</a>
    </c:if>
</p>

</body>
</html>