package com.shreestore.controller;

import com.shreestore.dao.ProductDAO;
import com.shreestore.dao.ProductVariantDAO;
import com.shreestore.dao.impl.ProductDAOImpl;
import com.shreestore.dao.impl.ProductVariantDAOImpl;
import com.shreestore.model.Product;
import com.shreestore.model.ProductVariant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/product-details")
public class ProductDetailsController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        ProductDAO productDAO = new ProductDAOImpl();
        ProductVariantDAO variantDAO = new ProductVariantDAOImpl();

        Product product = productDAO.getProductById(id);
        List<ProductVariant> variants = variantDAO.getVariantsByProductId(id);

        request.setAttribute("product", product);
        request.setAttribute("variants", variants);

        request.getRequestDispatcher("/WEB-INF/views/partials/product-details.jsp")
               .forward(request, response);
    }
}