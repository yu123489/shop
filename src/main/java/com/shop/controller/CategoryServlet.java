package com.shop.controller;

import com.shop.entity.Category;
import com.shop.service.CategoryService;
import com.shop.service.impl.CategoryServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@WebServlet("/category")
public class CategoryServlet extends HttpServlet {
    private final CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("edit".equals(action)) {
            // 回填编辑表单
            Integer id = Integer.valueOf(request.getParameter("id"));
            request.setAttribute("category", categoryService.getById(id));
            request.setAttribute("categories", categoryService.listAll());
            request.getRequestDispatcher("/category_list.jsp").forward(request, response);
            return;
        }

        if ("delete".equals(action)) {
            Integer id = Integer.valueOf(request.getParameter("id"));
            String error = categoryService.delete(id);
            redirect(request, response, error == null ? "删除成功" : error);
            return;
        }

        // 默认：列表
        request.setAttribute("categories", categoryService.listAll());
        request.getRequestDispatcher("/category_list.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String idStr = request.getParameter("id");
        String name = request.getParameter("name");
        String sortStr = request.getParameter("sortOrder");

        Category category = new Category();
        boolean isUpdate = idStr != null && !idStr.isEmpty();
        if (isUpdate) {
            category.setId(Integer.valueOf(idStr));
        }
        category.setName(name == null ? null : name.trim());
        category.setSortOrder(parseInt(sortStr));

        String error = categoryService.save(category);
        redirect(request, response, error == null ? (isUpdate ? "修改成功" : "新增成功") : error);
    }

    /** 排序号填错或留空时按 0 处理，避免 NumberFormatException */
    private Integer parseInt(String s) {
        if (s == null || s.trim().isEmpty()) {
            return 0;
        }
        try {
            return Integer.valueOf(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    /** 中文提示必须 URL 编码，否则 sendRedirect 会抛异常（订单模块踩过这个坑） */
    private void redirect(HttpServletRequest request, HttpServletResponse response, String msg)
            throws IOException {
        response.sendRedirect(request.getContextPath() + "/category?msg="
                + URLEncoder.encode(msg, StandardCharsets.UTF_8));
    }
}
