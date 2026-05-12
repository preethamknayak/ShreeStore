package com.shreestore.controller;

import com.shreestore.dao.OrderDAO;
import com.shreestore.dao.impl.OrderDAOImpl;
import com.shreestore.model.Order;
import com.shreestore.model.OrderItem;
import com.shreestore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/order-details")
public class OrderDetailsController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private OrderDAO dao;

    @Override
    public void init() {
        dao = new OrderDAOImpl();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String idParam = request.getParameter("id");
        if (idParam == null || idParam.isBlank()) {
            response.sendRedirect(request.getContextPath() + "/orders");
            return;
        }

        int orderId = Integer.parseInt(idParam);

        List<OrderItem> items = dao.getOrderItemsByOrderId(orderId);
        // Fetch the order itself so we can show id, date, status, total in the JSP
        List<Order> orders = dao.getOrdersByUserId(((User) session.getAttribute("user")).getId());
        Order order = orders.stream().filter(o -> o.getId() == orderId).findFirst().orElse(null);

        double total = items.stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum();

        request.setAttribute("items", items);
        request.setAttribute("order", order);
        request.setAttribute("total", total);

        request.getRequestDispatcher("/WEB-INF/views/partials/order-details.jsp").forward(request, response);
    }
}