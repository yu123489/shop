<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>修改商品</title>
</head>
<body>
<h2>修改商品</h2>

<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>

<form action="${pageContext.request.contextPath}/product" method="post">
    <input type="hidden" name="action" value="edit">
    <input type="hidden" name="id" value="${product.id}">

    分类ID：<input type="text" name="categoryId" value="${product.categoryId}" required><br>
    商品名称：<input type="text" name="name" value="${product.name}" required><br>
    价格：<input type="number" step="0.01" name="price" value="${product.price}" required><br>
    库存：<input type="number" name="stock" value="${product.stock}" required><br>
    图片地址：<input type="text" name="imageUrl" value="${product.imageUrl}"><br>
    商品描述：<textarea name="description">${product.description}</textarea><br>
    状态：
    <select name="status">
        <option value="1" ${product.status == 1 ? 'selected' : ''}>上架</option>
        <option value="0" ${product.status == 0 ? 'selected' : ''}>下架</option>
    </select><br>

    <button type="submit">保存修改</button>
    <a href="${pageContext.request.contextPath}/product?action=list">返回列表</a>
</form>
</body>
</html>