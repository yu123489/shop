<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>鲸选好物 - 登录</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
</head>
<body class="auth-body">
<div class="auth-card">
    <h2>鲸选好物</h2>
    <form action="${pageContext.request.contextPath}/login" method="post">
        <div class="form-row">
            <label>账号</label>
            <input type="text" name="username" required>
        </div>
        <div class="form-row">
            <label>密码</label>
            <input type="password" name="password" required>
        </div>
        <button type="submit" class="btn">登录</button>
    </form>
    <%
        String msg = (String) request.getAttribute("msg");
        if (msg != null) {
    %>
    <p class="msg"><%=msg%></p>
    <%}%>
    <div class="auth-link">
        <a href="${pageContext.request.contextPath}/register.jsp">没有账号？去注册</a>
    </div>
</div>
</body>
</html>
