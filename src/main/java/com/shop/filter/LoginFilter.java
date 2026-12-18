package com.shop.filter;

import com.shop.entity.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Set;

/**
 * 登录校验 + 权限拦截过滤器
 * 处理顺序：静态资源放行 -> 公开路径放行 -> 未登录拦截 -> 管理员权限判断 -> 放行
 */
@WebFilter("/*")
public class LoginFilter implements Filter {

    /** 不需要登录即可访问的路径 */
    private static final Set<String> ALLOW_PATHS = Set.of(
            "/login.jsp", "/login", "/logout",
            "/register.jsp", "/register");


    /** 仅管理员可访问的路径，按前缀匹配，可覆盖其子路径，例如 /product/add */
    private static final Set<String> ADMIN_PATHS = Set.of("/statistics.jsp", "/statistics", "/product", "/category");
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        String path = request.getServletPath();

        // 1. 静态资源直接放行，避免登录页样式丢失
        if (isStaticResource(path)) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2. 登录、退出等公开路径放行
        if (ALLOW_PATHS.contains(path)) {
            filterChain.doFilter(request, response);
            return;
        }

        // 3. 未登录拦截，跳转到登录页
        HttpSession session = request.getSession(false);
        User loginUser = session == null ? null : (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        // 4. 管理员权限判断，非管理员访问后台资源时拒绝
        if (isAdminPath(path) && !"admin".equals(loginUser.getRole())) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().write("权限不足，只有管理员可访问");
            return;
        }

        // 5. 全部校验通过，放行
        filterChain.doFilter(request, response);
    }

    /** 判断是否为静态资源 */
    private boolean isStaticResource(String path) {
        return path.startsWith("/css/") || path.startsWith("/js/") || path.startsWith("/images/")
                || path.endsWith(".css") || path.endsWith(".js")
                || path.endsWith(".png") || path.endsWith(".jpg") || path.endsWith(".jpeg")
                || path.endsWith(".gif") || path.endsWith(".ico")
                || path.endsWith(".woff") || path.endsWith(".woff2");
    }

    /** 判断是否属于管理员专属路径 */
    private boolean isAdminPath(String path) {
        for (String adminPath : ADMIN_PATHS) {
            if (path.startsWith(adminPath)) {
                return true;
            }
        }
        return false;
    }
}
