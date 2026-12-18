<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>鲸选好物 - 注册</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
</head>
<body class="auth-body">
<div class="auth-card">
    <h2>用户注册</h2>
    <form action="${pageContext.request.contextPath}/register" method="post">
        <div class="form-row">
            <label>账号</label>
            <input type="text" name="username" required maxlength="50">
        </div>
        <div class="form-row">
            <label>密码</label>
            <input type="password" name="password" required>
        </div>
        <div class="form-row">
            <label>确认密码</label>
            <input type="password" name="repassword" required>
        </div>
        <button type="submit" class="btn">注册</button>
    </form>
    <%
        String msg = (String) request.getAttribute("msg");
        if (msg != null) {
    %>
    <p class="msg"><%=msg%></p>
    <%}%>
    <div class="auth-link">
        <a href="${pageContext.request.contextPath}/login.jsp">已有账号，去登录</a>
    </div>
</div>
</body>
</html>
