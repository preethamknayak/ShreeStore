package com.shreestore.controller;

import com.shreestore.dao.CartDAO;
import com.shreestore.dao.impl.CartDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/remove-cart")
public class RemoveCartController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        CartDAO dao = new CartDAOImpl();
        dao.removeCartItem(id);

        response.sendRedirect("cart");
    }
}