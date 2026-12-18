package com.shop.controller;

import com.shop.entity.Cart;
import com.shop.entity.User;
import com.shop.service.CartService;
import com.shop.service.impl.CartServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private final CartService cartService = new CartServiceImpl();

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

        User loginUser = getLoginUser(req);
        if (loginUser == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String action = req.getParameter("action");
        if (action == null || action.isEmpty()) {
            action = "list";
        }

        switch (action) {
            case "list":
                list(req, resp, loginUser);
                break;
            case "add":
                add(req, resp, loginUser);
                break;
            case "update":
                update(req, resp, loginUser);
                break;
            case "delete":
                delete(req, resp, loginUser);
                break;
            default:
                list(req, resp, loginUser);
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp, User loginUser)
            throws ServletException, IOException {
        int page = parseInt(req.getParameter("page"), 1);
        int pageSize = parseInt(req.getParameter("pageSize"), 5);

        int total = cartService.countCart(loginUser.getId());
        int totalPages = (total + pageSize - 1) / pageSize;
        if (page < 1) page = 1;
        if (totalPages > 0 && page > totalPages) page = totalPages;

        List<Cart> carts = cartService.getCartPage(loginUser.getId(), page, pageSize);
        BigDecimal totalAmount = cartService.getTotalAmount(loginUser.getId());

        req.setAttribute("carts", carts);
        req.setAttribute("page", page);
        req.setAttribute("pageSize", pageSize);
        req.setAttribute("total", total);
        req.setAttribute("totalPages", totalPages);
        req.setAttribute("totalAmount", totalAmount);

        // 一次性提示消息
        Object err = req.getSession().getAttribute("cartError");
        if (err != null) {
            req.setAttribute("error", err);
            req.getSession().removeAttribute("cartError");
        }
        Object msg = req.getSession().getAttribute("cartMsg");
        if (msg != null) {
            req.setAttribute("msg", msg);
            req.getSession().removeAttribute("cartMsg");
        }

        req.getRequestDispatcher("/cart_list.jsp").forward(req, resp);
    }

    private void add(HttpServletRequest req, HttpServletResponse resp, User loginUser)
            throws IOException {
        Integer productId = parseInteger(req.getParameter("productId"));
        int quantity = parseInt(req.getParameter("quantity"), 1);

        String err = cartService.addToCart(loginUser.getId(), productId, quantity);
        if (err != null) {
            req.getSession().setAttribute("cartError", err);
        } else {
            req.getSession().setAttribute("cartMsg", "已加入购物车");
        }

        resp.sendRedirect(req.getContextPath() + "/cart?action=list");
    }

    private void update(HttpServletRequest req, HttpServletResponse resp, User loginUser)
            throws IOException {
        Integer cartId = parseInteger(req.getParameter("id"));
        Integer quantity = parseInteger(req.getParameter("quantity"));

        String err = cartService.updateQuantity(loginUser.getId(), cartId, quantity);
        if (err != null) {
            req.getSession().setAttribute("cartError", err);
        }

        resp.sendRedirect(req.getContextPath() + "/cart?action=list");
    }

    private void delete(HttpServletRequest req, HttpServletResponse resp, User loginUser)
            throws IOException {
        Integer cartId = parseInteger(req.getParameter("id"));

        String err = cartService.deleteItem(loginUser.getId(), cartId);
        if (err != null) {
            req.getSession().setAttribute("cartError", err);
        } else {
            req.getSession().setAttribute("cartMsg", "已删除购物车条目");
        }

        resp.sendRedirect(req.getContextPath() + "/cart?action=list");
    }

    private User getLoginUser(HttpServletRequest req) {
        Object obj = req.getSession().getAttribute("loginUser");
        if (obj instanceof User user) {
            return user;
        }
        return null;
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