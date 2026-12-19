<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>商品列表 - 鲸选好物</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
</head>
<body>
<% request.setAttribute("activeMenu", "product"); %>
<%@ include file="common/header.jsp" %>
<div class="layout">
    <%@ include file="common/sidebar.jsp" %>
    <div class="content">
        <h3>商品列表</h3>

        <c:if test="${not empty error}">
            <p class="msg">${error}</p>
        </c:if>

        <%-- 搜索条件 --%>
        <div class="card">
            <h4>搜索商品</h4>
            <form action="${pageContext.request.contextPath}/product" method="get">
                <input type="hidden" name="action" value="list">
                <div class="form-row">
                    <label>分类ID</label>
                    <input type="text" name="categoryId" value="${categoryId}">
                </div>
                <div class="form-row">
                    <label>关键词</label>
                    <input type="text" name="keyword" value="${keyword}">
                </div>
                <button type="submit" class="btn">搜索</button>
            </form>
        </div>

        <c:if test="${sessionScope.loginUser != null && sessionScope.loginUser.role == 'admin'}">
            <p><a class="btn btn-plain" href="${pageContext.request.contextPath}/product?action=toAdd">新增商品</a></p>
        </c:if>

        <table class="table">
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
                    <td>
                        <span class="badge ${p.status == 1 ? 'badge-done' : 'badge-cancel'}">${p.status == 1 ? '上架' : '下架'}</span>
                    </td>
                    <td>
                        <a class="btn btn-sm btn-plain"
                           href="${pageContext.request.contextPath}/product?action=detail&id=${p.id}">详情</a>

                        <c:if test="${sessionScope.loginUser != null && sessionScope.loginUser.role == 'admin'}">
                            <a class="btn btn-sm btn-plain"
                               href="${pageContext.request.contextPath}/product?action=toEdit&id=${p.id}">修改</a>

                            <form action="${pageContext.request.contextPath}/product" method="post" style="display:inline"
                                  onsubmit="return confirm('确认删除该商品？')">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="${p.id}">
                                <button type="submit" class="btn btn-sm btn-danger">删除</button>
                            </form>

                            <form action="${pageContext.request.contextPath}/product" method="post" style="display:inline">
                                <input type="hidden" name="action" value="changeStatus">
                                <input type="hidden" name="id" value="${p.id}">
                                <input type="hidden" name="status" value="${p.status == 1 ? 0 : 1}">
                                <button type="submit" class="btn btn-sm">${p.status == 1 ? '下架' : '上架'}</button>
                            </form>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty products}">
                <tr><td colspan="8" class="empty">暂无商品</td></tr>
            </c:if>
        </table>

        <p>
            共 ${total} 条，第 ${page}/${totalPages == 0 ? 1 : totalPages} 页
            <c:if test="${page > 1}">
                <a class="btn btn-sm btn-plain"
                   href="${pageContext.request.contextPath}/product?action=list&page=${page - 1}&pageSize=${pageSize}&categoryId=${categoryId}&keyword=${keyword}">上一页</a>
            </c:if>
            <c:if test="${page < totalPages}">
                <a class="btn btn-sm btn-plain"
                   href="${pageContext.request.contextPath}/product?action=list&page=${page + 1}&pageSize=${pageSize}&categoryId=${categoryId}&keyword=${keyword}">下一页</a>
            </c:if>
        </p>
    </div>
</div>
</body>
</html>
