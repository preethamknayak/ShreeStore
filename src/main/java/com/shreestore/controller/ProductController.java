package com.shreestore.controller;

import com.shreestore.dao.ProductDAO;
import com.shreestore.dao.impl.ProductDAOImpl;
import com.shreestore.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/products")
public class ProductController extends HttpServlet {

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

        ProductDAO dao = new ProductDAOImpl();

        String category = request.getParameter("category");
        String search = request.getParameter("search");

        List<Product> products;

        // SEARCH
        if (search != null && !search.isEmpty()) {

            products = dao.searchProducts(search);

        }

        // CATEGORY FILTER
        else if (category != null && !category.isEmpty()) {

            int categoryId = Integer.parseInt(category);

            products = dao.getProductsByCategory(categoryId);

        }

        // ALL PRODUCTS
        else {

            products = dao.getAllProducts();
        }

        request.setAttribute("products", products);

        // CORRECT JSP PATH
        request.getRequestDispatcher("/WEB-INF/views/partials/products.jsp")
               .forward(request, response);
    }
}