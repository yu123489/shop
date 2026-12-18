package com.shop.controller;

import com.shop.entity.Order;
import com.shop.entity.OrderItem;
import com.shop.entity.User;
import com.shop.service.OrderService;
import com.shop.service.impl.OrderServiceImpl;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {
    private final OrderService orderService = new OrderServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }
        switch (action) {
            case "list":
                list(request, response);
                break;
            case "detail":
                detail(request, response);
                break;
            case "add":
                add(request, response);
                break;
            case "updateStatus":
                updateStatus(request, response);
                break;
            case "checkout":
                checkout(request, response);
                break;
            default:
                list(request, response);

        }
    }

    /** 订单列表：管理员看全部，普通用户只看自己的 */
    private void list(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User loginUser = getLoginUser(request);
        List<Order> orders = isAdmin(loginUser)
                ? orderService.getAllOrders()
                : orderService.getOrdersByUser(loginUser.getId());
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/order_list.jsp").forward(request, response);
    }

    /** 订单详情：查询订单和明细 */
    private void detail(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Integer id = Integer.valueOf(request.getParameter("id"));
        Order order = orderService.getOrderById(id);
        User loginUser = getLoginUser(request);
        // 越权防护：普通用户只能查看自己的订单
        if (order == null || (!isAdmin(loginUser) && !order.getUserId().equals(loginUser.getId()))) {
            response.getWriter().write("无权查看该订单");
            return;
        }
        List<OrderItem> items = orderService.getOrderItems(id);
        request.setAttribute("order", order);
        request.setAttribute("items", items);
        request.getRequestDispatcher("/order_detail.jsp").forward(request, response);
    }

    /** 下单 */
    private void add(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User loginUser = getLoginUser(request);
        Integer productId = Integer.valueOf(request.getParameter("productId"));
        Integer quantity = Integer.valueOf(request.getParameter("quantity"));
        boolean ok = orderService.createOrder(loginUser.getId(), productId, quantity);
        // 下单成功回列表，失败回列表并带提示
        response.sendRedirect(request.getContextPath() + "/order?action=list&msg="
                + URLEncoder.encode(ok ? "下单成功" : "下单失败，库存不足", StandardCharsets.UTF_8));

    }
    /** 购物车结算下单 */
    private void checkout(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User loginUser = getLoginUser(request);
        String error = orderService.createOrderFromCart(loginUser.getId());
        response.sendRedirect(request.getContextPath() + "/order?action=list&msg="
                + URLEncoder.encode(error == null ? "下单成功" : error, StandardCharsets.UTF_8));
    }


    /** 修改订单状态：仅管理员可操作 */
    private void updateStatus(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User loginUser = getLoginUser(request);
        if (!isAdmin(loginUser)) {
            response.getWriter().write("权限不足，只有管理员可修改订单状态");
            return;
        }
        Integer id = Integer.valueOf(request.getParameter("id"));
        String status = request.getParameter("status");
        orderService.updateStatus(id, status);
        response.sendRedirect(request.getContextPath() + "/order?action=list");
    }

    private User getLoginUser(HttpServletRequest request) {
        HttpSession session = request.getSession();
        return (User) session.getAttribute("loginUser");
    }

    private boolean isAdmin(User user) {
        return user != null && "admin".equals(user.getRole());
    }
}
