package com.shreestore.util;

import com.shreestore.dao.ProductDAO;
import com.shreestore.dao.impl.ProductDAOImpl;
import com.shreestore.model.Product;

import java.util.List;

public class TestDAO {

    public static void main(String[] args) {

        ProductDAO productDAO = new ProductDAOImpl();

        // 1. Get all products
        List<Product> products = productDAO.getAllProducts();

        System.out.println("---- ALL PRODUCTS ----");

        for (Product p : products) {
            System.out.println(
                    p.getId() + " | " +
                    p.getName() + " | " +
                    p.getPrice() + " | Category: " +
                    p.getCategoryId()
            );
        }

        // 2. Search test
        System.out.println("\n---- SEARCH: 'shirt' ----");
        List<Product> search = productDAO.searchProducts("shirt");

        for (Product p : search) {
            System.out.println(p.getName());
        }

        // 3. Filter by category
        System.out.println("\n---- CATEGORY: MEN ----");
        List<Product> men = productDAO.getProductsByCategory(1);

        for (Product p : men) {
            System.out.println(p.getName());
        }

        // 4. Price filter
        System.out.println("\n---- PRICE FILTER 300 to 800 ----");
        List<Product> price = productDAO.filterProducts(300, 800);

        for (Product p : price) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }
    }
}