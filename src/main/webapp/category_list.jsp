<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>鲸选好物 - 分类管理</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
</head>
<body>
<% request.setAttribute("activeMenu", "category"); %>
<%@ include file="common/header.jsp" %>
<div class="layout">
    <%@ include file="common/sidebar.jsp" %>
    <div class="content">
        <h3>分类管理</h3>

        <c:if test="${not empty param.msg}">
            <p class="msg">${param.msg}</p>
        </c:if>

        <%-- 新增 / 编辑表单：有 category 说明是编辑 --%>
        <div class="card">
            <h4>${empty category ? '新增分类' : '编辑分类'}</h4>
            <form action="${pageContext.request.contextPath}/category" method="post">
                <input type="hidden" name="id" value="${category.id}">
                <div class="form-row">
                    <label>分类名称</label>
                    <input type="text" name="name" value="${category.name}" maxlength="50" required>
                </div>
                <div class="form-row">
                    <label>排序号</label>
                    <input type="number" name="sortOrder" value="${empty category ? 0 : category.sortOrder}">
                </div>
                <button type="submit" class="btn">${empty category ? '新增' : '保存修改'}</button>
                <c:if test="${not empty category}">
                    <a class="btn btn-plain" href="${pageContext.request.contextPath}/category">取消</a>
                </c:if>
            </form>
        </div>

        <table class="table">
            <tr>
                <th>ID</th><th>分类名称</th><th>排序号</th><th>创建时间</th><th>操作</th>
            </tr>
            <c:forEach var="c" items="${categories}">
                <tr>
                    <td>${c.id}</td>
                    <td>${c.name}</td>
                    <td>${c.sortOrder}</td>
                    <td>${c.createTime}</td>
                    <td>
                        <a class="btn btn-sm btn-plain"
                           href="${pageContext.request.contextPath}/category?action=edit&id=${c.id}">编辑</a>
                        <a class="btn btn-sm btn-danger"
                           href="${pageContext.request.contextPath}/category?action=delete&id=${c.id}"
                           onclick="return confirm('确定删除该分类？')">删除</a>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty categories}">
                <tr><td colspan="5" class="empty">暂无分类，先在上面的表单里新增一个</td></tr>
            </c:if>
        </table>
    </div>
</div>
</body>
</html>
