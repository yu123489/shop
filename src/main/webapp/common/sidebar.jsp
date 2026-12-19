<%-- 公共侧边栏片段：activeMenu 由各页面在 include 之前用 request.setAttribute 设置 --%>
<%@ page pageEncoding="UTF-8" %>

<%
    String activeMenu = (String) request.getAttribute("activeMenu");
    Object loginUser = session.getAttribute("loginUser");
    boolean isAdmin = loginUser != null
            && "admin".equals(((com.shop.entity.User) loginUser).getRole());
%>
<div class="sidebar">
    <a href="${pageContext.request.contextPath}/index.jsp"
       class="<%= "index".equals(activeMenu) ? "active" : "" %>">首页</a>
    <a href="${pageContext.request.contextPath}/order?action=list"
       class="<%= "order".equals(activeMenu) ? "active" : "" %>">我的订单</a>
    <a href="${pageContext.request.contextPath}/cart?action=list"
       class="<%= "cart".equals(activeMenu) ? "active" : "" %>">我的购物车</a>

    <a href="${pageContext.request.contextPath}/product"
       class="<%= "product".equals(activeMenu) ? "active" : "" %>"><%= isAdmin ? "商品管理" : "商品浏览" %></a>

    <a href="${pageContext.request.contextPath}/category"
       class="<%= "category".equals(activeMenu) ? "active" : "" %>"><%= isAdmin ? "分类管理" : " " %></a>


    <% if (isAdmin) { %>
    <a href="${pageContext.request.contextPath}/statistics"
       class="<%= "statistics".equals(activeMenu) ? "active" : "" %>">统计看板</a>

    <% } %>
</div>
