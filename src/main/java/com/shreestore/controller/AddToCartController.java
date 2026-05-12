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
import com.shreestore.dao.ProductVariantDAO;
import com.shreestore.dao.impl.ProductVariantDAOImpl;

import java.io.IOException;

@WebServlet("/add-to-cart")
public class AddToCartController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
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

        // GET PRODUCT DATA
        int productId = Integer.parseInt(
                request.getParameter("productId"));

        String size = request.getParameter("size");

        // CREATE CART OBJECT
        Cart cart = new Cart();

        cart.setUserId(user.getId());
        cart.setProductId(productId);
        cart.setSize(size);
        int quantity =
                Integer.parseInt(request.getParameter("quantity"));

        cart.setQuantity(quantity);

        // SAVE TO DATABASE
        CartDAO dao = new CartDAOImpl();
        ProductVariantDAO variantDAO =
                new ProductVariantDAOImpl();

        int stock =
                variantDAO.getStock(productId, size);

        if (stock <= 0) {

            response.getWriter().println("Product Out of Stock");

            return;
        }
        dao.addToCart(cart);

        // REDIRECT
        response.sendRedirect("cart");
    }
}