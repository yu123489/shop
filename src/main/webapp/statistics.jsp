<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>统计看板</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
</head>
<body>
<% request.setAttribute("activeMenu", "statistics"); %>
<%@ include file="common/header.jsp" %>
<div class="layout">
    <%@ include file="common/sidebar.jsp" %>
    <div class="content">
        <h3>管理员统计看板</h3>
        <div class="card">ECharts 图表后续再写</div>
    </div>
</div>
</body>
</html>
