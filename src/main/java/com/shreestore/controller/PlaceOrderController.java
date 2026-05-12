package com.shreestore.controller;

import com.shreestore.dao.*;
import com.shreestore.dao.impl.*;
import com.shreestore.model.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

import com.shreestore.dao.ProductVariantDAO;
import com.shreestore.dao.impl.ProductVariantDAOImpl;

@WebServlet("/place-order")
public class PlaceOrderController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        CartDAO cartDAO = new CartDAOImpl();
        ProductVariantDAO variantDAO = new ProductVariantDAOImpl();
        OrderDAO orderDAO = new OrderDAOImpl();

        List<Cart> cartItems = cartDAO.getCartByUserId(user.getId());

        double total = 0;
        for (Cart c : cartItems) {
        	int availableStock =
        	        variantDAO.getStock(
        	                c.getProductId(),
        	                c.getSize());

        	if (c.getQuantity() > availableStock) {

        	    response.getWriter().println(
        	        "Not enough stock for product ID: "
        	        + c.getProductId());

        	    return;
        	}
            total += c.getPrice() * c.getQuantity();
            variantDAO.reduceStock(
                    c.getProductId(),
                    c.getSize(),
                    c.getQuantity());
        }

        // Create Order
        Order order = new Order();
        order.setUserId(user.getId());
        order.setTotalAmount(total);
        order.setStatus("PLACED");

        int orderId = orderDAO.createOrder(order);

        // Insert Order Items
        for (Cart c : cartItems) {

            OrderItem item = new OrderItem();
            item.setOrderId(orderId);
            item.setProductId(c.getProductId());
            item.setSize(c.getSize());
            item.setQuantity(c.getQuantity());
            item.setPrice(c.getPrice());

            orderDAO.addOrderItem(item);
        }

        // Clear Cart
        cartDAO.clearCart(user.getId());

        response.sendRedirect(request.getContextPath() + "/orders");
    }
}