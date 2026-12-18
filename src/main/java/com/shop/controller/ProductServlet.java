package com.shop.controller;

import com.shop.entity.Product;
import com.shop.entity.User;
import com.shop.service.ProductService;
import com.shop.service.impl.ProductServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/product")
public class ProductServlet extends HttpServlet {

    private final ProductService productService = new ProductServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        doPost(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        String action = req.getParameter("action");
        if (action == null || action.isEmpty()) {
            action = "list";
        }

        switch (action) {
            case "list":
                list(req, resp);
                break;
            case "toAdd":
                toAdd(req, resp);
                break;
            case "add":
                add(req, resp);
                break;
            case "toEdit":
                toEdit(req, resp);
                break;
            case "edit":
                edit(req, resp);
                break;
            case "delete":
                delete(req, resp);
                break;
            case "detail":
                detail(req, resp);
                break;
            case "changeStatus":
                changeStatus(req, resp);
                break;
            default:
                list(req, resp);
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int page = parseInt(req.getParameter("page"), 1);
        int pageSize = parseInt(req.getParameter("pageSize"), 6);
        Integer categoryId = parseInteger(req.getParameter("categoryId"));
        String keyword = req.getParameter("keyword");

        int total = productService.count(categoryId, keyword);
        int totalPages = (total + pageSize - 1) / pageSize;
        if (page < 1) page = 1;
        if (totalPages > 0 && page > totalPages) page = totalPages;

        List<Product> products = productService.selectPage(categoryId, keyword, page, pageSize);

        req.setAttribute("products", products);
        req.setAttribute("page", page);
        req.setAttribute("pageSize", pageSize);
        req.setAttribute("total", total);
        req.setAttribute("totalPages", totalPages);
        req.setAttribute("categoryId", categoryId);
        req.setAttribute("keyword", keyword);
        req.getRequestDispatcher("/product_list.jsp").forward(req, resp);
    }

    private void toAdd(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isAdmin(req)) {
            resp.sendRedirect(req.getContextPath() + "/product?action=list");
            return;
        }
        req.getRequestDispatcher("/product_add.jsp").forward(req, resp);
    }

    private void add(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isAdmin(req)) {
            resp.sendRedirect(req.getContextPath() + "/product?action=list");
            return;
        }

        Product p = readProduct(req);
        String err = productService.add(p);
        if (err != null) {
            req.setAttribute("error", err);
            req.setAttribute("product", p);
            req.getRequestDispatcher("/product_add.jsp").forward(req, resp);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/product?action=list");
    }

    private void toEdit(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isAdmin(req)) {
            resp.sendRedirect(req.getContextPath() + "/product?action=list");
            return;
        }
        Integer id = parseInteger(req.getParameter("id"));
        Product p = id == null ? null : productService.getById(id);
        if (p == null) {
            resp.sendRedirect(req.getContextPath() + "/product?action=list");
            return;
        }
        req.setAttribute("product", p);
        req.getRequestDispatcher("/product_edit.jsp").forward(req, resp);
    }

    private void edit(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isAdmin(req)) {
            resp.sendRedirect(req.getContextPath() + "/product?action=list");
            return;
        }
        Product p = readProduct(req);
        p.setId(parseInteger(req.getParameter("id")));
        String err = productService.update(p);
        if (err != null) {
            req.setAttribute("error", err);
            req.setAttribute("product", p);
            req.getRequestDispatcher("/product_edit.jsp").forward(req, resp);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/product?action=list");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        if (!isAdmin(req)) {
            resp.sendRedirect(req.getContextPath() + "/product?action=list");
            return;
        }
        Integer id = parseInteger(req.getParameter("id"));
        String err = productService.delete(id);
        if (err != null) {
            req.setAttribute("error", err);
            list(req, resp);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/product?action=list");
    }

    private void detail(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Integer id = parseInteger(req.getParameter("id"));
        Product p = id == null ? null : productService.getById(id);
        if (p == null) {
            resp.sendRedirect(req.getContextPath() + "/product?action=list");
            return;
        }
        req.setAttribute("product", p);
        req.getRequestDispatcher("/product_detail.jsp").forward(req, resp);
    }

    private void changeStatus(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        if (!isAdmin(req)) {
            resp.sendRedirect(req.getContextPath() + "/product?action=list");
            return;
        }
        Integer id = parseInteger(req.getParameter("id"));
        Integer status = parseInteger(req.getParameter("status"));
        productService.changeStatus(id, status);
        resp.sendRedirect(req.getContextPath() + "/product?action=list");
    }

    private Product readProduct(HttpServletRequest req) {
        Product p = new Product();
        p.setCategoryId(parseInteger(req.getParameter("categoryId")));
        p.setName(req.getParameter("name"));
        String price = req.getParameter("price");
        p.setPrice(price == null || price.trim().isEmpty() ? null : new BigDecimal(price.trim()));
        p.setStock(parseInteger(req.getParameter("stock")));
        p.setImageUrl(req.getParameter("imageUrl"));
        p.setDescription(req.getParameter("description"));
        p.setStatus(parseInt(req.getParameter("status"), 1));
        return p;
    }

    private boolean isAdmin(HttpServletRequest req) {
        Object obj = req.getSession().getAttribute("loginUser");
        if (obj instanceof User user) {
            return "admin".equalsIgnoreCase(user.getRole());
        }
        return false;
    }

    private Integer parseInteger(String s) {
        try {
            return s == null || s.trim().isEmpty() ? null : Integer.valueOf(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private int parseInt(String s, int def) {
        try {
            return s == null || s.trim().isEmpty() ? def : Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }
}