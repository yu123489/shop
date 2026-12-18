<%-- 公共导航栏片段：不要写 page / taglib 指令 --%>
<%@ page pageEncoding="UTF-8" %>
<div class="topbar">
    <div class="logo">鲸选好物</div>
    <div class="user">
        欢迎，${sessionScope.loginUser.username}
        &nbsp;|&nbsp;
        <a href="${pageContext.request.contextPath}/logout">退出登录</a>
    </div>
</div>
