<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>首页</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
</head>
<body>
<% request.setAttribute("activeMenu", "index"); %>
<%@ include file="common/header.jsp" %>
<div class="layout">
    <%@ include file="common/sidebar.jsp" %>
    <div class="content">
        <div class="card">
            <h3>欢迎，${sessionScope.loginUser.username}</h3>
            <p>当前身份：${sessionScope.loginUser.role}</p>
            <p>从左侧菜单进入各功能模块。</p>
        </div>
    </div>
</div>
</body>
</html>
