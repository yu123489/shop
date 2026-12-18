package com.shop.controller;

import com.shop.entity.User;
import com.shop.service.UserService;
import com.shop.service.impl.UserServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final UserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String repassword = request.getParameter("repassword");

        // 表单校验
        String error = null;
        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {
            error = "用户名和密码不能为空";
        } else if (!password.equals(repassword)) {
            error = "两次输入的密码不一致";
        } else if (username.trim().length() > 50) {
            error = "用户名不能超过 50 个字符";
        }

        // 业务校验（查重 + 入库）
        if (error == null) {
            User user = new User();
            user.setUsername(username.trim());
            user.setPassword(password);
            error = userService.register(user);
        }

        // 注意：提示文字是中文，不能拼进 sendRedirect 的地址里，
        // 所以这里统一用 forward（转发），login.jsp / register.jsp 用 request.getAttribute 取 msg
        if (error == null) {
            request.setAttribute("msg", "注册成功，请登录");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        } else {
            request.setAttribute("msg", error);
            request.getRequestDispatcher("/register.jsp").forward(request, response);
        }
    }
}
