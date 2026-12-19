<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>我的购物车 - 鲸选好物</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
</head>
<body>
<% request.setAttribute("activeMenu", "cart"); %>
<%@ include file="common/header.jsp" %>
<div class="layout">
    <%@ include file="common/sidebar.jsp" %>
    <div class="content">
        <h3>我的购物车</h3>

        <c:if test="${not empty error}">
            <p class="msg">${error}</p>
        </c:if>
        <c:if test="${not empty msg}">
            <p class="tip">${msg}</p>
        </c:if>

        <c:if test="${empty carts}">
            <div class="card">
                <p>购物车为空，<a href="${pageContext.request.contextPath}/product?action=list">去逛逛</a></p>
            </div>
        </c:if>

        <c:if test="${not empty carts}">
            <table class="table">
                <tr>
                    <th>图片</th>
                    <th>商品名称</th>
                    <th>单价</th>
                    <th>数量</th>
                    <th>小计</th>
                    <th>操作</th>
                </tr>
                <c:forEach items="${carts}" var="c">
                    <tr>
                        <td>
                            <c:if test="${not empty c.imageUrl}">
                                <img src="${pageContext.request.contextPath}/${c.imageUrl}" width="60" height="60" alt="商品图片">
                            </c:if>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/product?action=detail&id=${c.productId}">
                                    ${c.productName}
                            </a>
                            <c:if test="${c.productStatus == 0}">
                                <span class="badge badge-cancel">已下架</span>
                            </c:if>
                        </td>
                        <td><fmt:formatNumber value="${c.price}" pattern="0.00"/></td>
                        <td>
                            <form action="${pageContext.request.contextPath}/cart" method="post" style="display:inline">
                                <input type="hidden" name="action" value="update">
                                <input type="hidden" name="id" value="${c.id}">
                                <input type="number" name="quantity" value="${c.quantity}" min="1" max="${c.stock}" style="width:60px">
                                <button type="submit" class="btn btn-sm">修改</button>
                            </form>
                            <div>库存：${c.stock}</div>
                        </td>
                        <td><fmt:formatNumber value="${c.subtotal}" pattern="0.00"/></td>
                        <td>
                            <form action="${pageContext.request.contextPath}/cart" method="post" style="display:inline"
                                  onsubmit="return confirm('确认删除该条目？')">
                                <input type="hidden" name="action" value="delete">
                                <input type="hidden" name="id" value="${c.id}">
                                <button type="submit" class="btn btn-sm btn-danger">删除</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>

            <p>
                合计金额：<strong><fmt:formatNumber value="${totalAmount}" pattern="0.00"/></strong> 元
            </p>

            <form action="${pageContext.request.contextPath}/order" method="post">
                <input type="hidden" name="action" value="checkout">
                <button type="submit" class="btn">结算下单</button>
            </form>

            <p>
                共 ${total} 条，第 ${page}/${totalPages == 0 ? 1 : totalPages} 页
                <c:if test="${page > 1}">
                    <a class="btn btn-sm btn-plain"
                       href="${pageContext.request.contextPath}/cart?action=list&page=${page - 1}&pageSize=${pageSize}">上一页</a>
                </c:if>
                <c:if test="${page < totalPages}">
                    <a class="btn btn-sm btn-plain"
                       href="${pageContext.request.contextPath}/cart?action=list&page=${page + 1}&pageSize=${pageSize}">下一页</a>
                </c:if>
            </p>

            <p>
                <a class="btn btn-plain" href="${pageContext.request.contextPath}/product?action=list">继续购物</a>
            </p>
        </c:if>
    </div>
</div>
</body>
</html>
