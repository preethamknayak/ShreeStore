package com.shreestore.controller;

import com.shreestore.dao.CartDAO;
import com.shreestore.dao.impl.CartDAOImpl;
import com.shreestore.model.Cart;
import com.shreestore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/checkout")
public class CheckoutController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // SESSION CHECK
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // GET USER
        User user = (User) session.getAttribute("user");

        // GET CART ITEMS
        CartDAO dao = new CartDAOImpl();

        List<Cart> cartItems =
                dao.getCartByUserId(user.getId());

        // CALCULATE TOTAL
        double total = 0;

        for (Cart c : cartItems) {
            total += c.getPrice() * c.getQuantity();
        }

        // SEND DATA TO JSP
        request.setAttribute("cartItems", cartItems);
        request.setAttribute("total", total);

        // FORWARD
        request.getRequestDispatcher("/WEB-INF/views/partials/checkout.jsp")
               .forward(request, response);
    }
}