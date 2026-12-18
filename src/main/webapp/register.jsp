<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>注册</title>
</head>
<body>
<h3>用户注册</h3>
<form action="${pageContext.request.contextPath}/register" method="post">
    账号：<input type="text" name="username" required maxlength="50"><br>
    密码：<input type="password" name="password" required><br>
    确认密码：<input type="password" name="repassword" required><br>
    <input type="submit" value="注册">
</form>
<%
    String msg = (String) request.getAttribute("msg");
    if (msg != null) {
%>
<p style="color:red"><%=msg%></p>
<%}%>
<a href="${pageContext.request.contextPath}/login.jsp">已有账号，去登录</a>
</body>
</html>
