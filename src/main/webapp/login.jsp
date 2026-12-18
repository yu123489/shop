<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>登录</title>
</head>
<body>
<form action="${pageContext.request.contextPath}/login" method="post">
    账号：<input type="text" name="username" required><br>
    密码：<input type="password" name="password" required><br>
    <input type="submit" value="登录">
</form>
<a href="${pageContext.request.contextPath}/register.jsp">没有账号？去注册</a>
<%
    String msg = (String) request.getAttribute("msg");
    if(msg != null){
%>
<p style="color:red"><%=msg%></p>
<%}%>
</body>
</html>
