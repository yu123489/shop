<%@ page import="com.shop.entity.User" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>首页</title>
</head>
<body>
<%
    User u = (User) session.getAttribute("loginUser");
    if(u != null){
%>
欢迎：<%=u.getUsername() %>，身份：<%=u.getRole() %>
<br>
<% if("admin".equals(u.getRole())){ %>
<a href="statistics.jsp">管理员统计看板</a><br>
<% } %>
<br>
<a href="logout">退出登录</a>
<a href="order?action=list">我的订单</a>

<%}%>
</body>
</html>
