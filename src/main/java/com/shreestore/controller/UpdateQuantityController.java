package com.shreestore.controller;

import com.shreestore.dao.CartDAO;
import com.shreestore.dao.impl.CartDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/update-cart")
public class UpdateQuantityController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int cartId =
                Integer.parseInt(request.getParameter("cartId"));

        int quantity =
                Integer.parseInt(request.getParameter("quantity"));

        CartDAO dao = new CartDAOImpl();

        dao.updateQuantity(cartId, quantity);

        response.sendRedirect("cart");
    }
}