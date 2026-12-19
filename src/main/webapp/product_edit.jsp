<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>修改商品 - 鲸选好物</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
</head>
<body>
<% request.setAttribute("activeMenu", "product"); %>
<%@ include file="common/header.jsp" %>
<div class="layout">
    <%@ include file="common/sidebar.jsp" %>
    <div class="content">
        <h3>修改商品</h3>

        <c:if test="${not empty error}">
            <p class="msg">${error}</p>
        </c:if>

        <div class="card">
            <h4>修改商品信息</h4>
            <form action="${pageContext.request.contextPath}/product" method="post">
                <input type="hidden" name="action" value="edit">
                <input type="hidden" name="id" value="${product.id}">

                <div class="form-row">
                    <label>分类ID</label>
                    <input type="text" name="categoryId" value="${product.categoryId}" required>
                </div>
                <div class="form-row">
                    <label>商品名称</label>
                    <input type="text" name="name" value="${product.name}" required>
                </div>
                <div class="form-row">
                    <label>价格</label>
                    <input type="number" step="0.01" name="price" value="${product.price}" required>
                </div>
                <div class="form-row">
                    <label>库存</label>
                    <input type="number" name="stock" value="${product.stock}" required>
                </div>
                <div class="form-row">
                    <label>图片地址</label>
                    <input type="text" name="imageUrl" value="${product.imageUrl}">
                </div>
                <div class="form-row">
                    <label>商品描述</label>
                    <textarea name="description">${product.description}</textarea>
                </div>
                <div class="form-row">
                    <label>状态</label>
                    <select name="status">
                        <option value="1" ${product.status == 1 ? 'selected' : ''}>上架</option>
                        <option value="0" ${product.status == 0 ? 'selected' : ''}>下架</option>
                    </select>
                </div>

                <button type="submit" class="btn">保存修改</button>
                <a class="btn btn-plain" href="${pageContext.request.contextPath}/product?action=list">返回列表</a>
            </form>
        </div>
    </div>
</div>
</body>
</html>
