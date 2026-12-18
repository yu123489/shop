<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>订单列表</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
</head>
<body>
<% request.setAttribute("activeMenu", "order"); %>
<%@ include file="common/header.jsp" %>
<div class="layout">
    <%@ include file="common/sidebar.jsp" %>
    <div class="content">
        <h3>订单列表</h3>

        <c:if test="${not empty param.msg}">
            <p class="msg">${param.msg}</p>
        </c:if>

        <div class="card">
            <%-- 临时下单入口，等队友的购物车做好后改成从购物车提交 --%>
            <form action="order" method="post">
                <input type="hidden" name="action" value="add">
                <div class="form-row">
                    <label>商品 id</label>
                    <input type="number" name="productId" value="1" required>
                </div>
                <div class="form-row">
                    <label>数量</label>
                    <input type="number" name="quantity" value="1" min="1" required>
                </div>
                <button type="submit" class="btn">立即下单</button>
            </form>
        </div>


        <table class="table">
            <tr>
                <th>订单号</th><th>总金额</th><th>状态</th><th>下单时间</th><th>操作</th>
            </tr>
            <c:forEach var="o" items="${orders}">
                <c:if test="${empty orders}">
                    <tr><td colspan="5" class="empty">暂无订单，先下一单试试</td></tr>
                </c:if>

                <tr>
                    <td>${o.orderNo}</td>
                    <td>￥${o.totalAmount}</td>
                    <td><span class="badge ${o.statusClass}">${o.statusText}</span></td>
                    <td>${o.createTime}</td>
                    <td>
                        <a href="order?action=detail&id=${o.id}">查看明细</a>
                        <c:if test="${sessionScope.loginUser.role == 'admin'}">
                            <form action="order" method="post" style="display:inline">
                                <input type="hidden" name="action" value="updateStatus">
                                <input type="hidden" name="id" value="${o.id}">
                                <select name="status">
                                    <option value="unpaid">未支付</option>
                                    <option value="paid">已支付</option>
                                    <option value="shipped">已发货</option>
                                    <option value="done">已完成</option>
                                    <option value="cancel">已取消</option>
                                </select>
                                <input type="submit" class="btn" value="修改">
                            </form>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>
</div>
</body>
</html>
