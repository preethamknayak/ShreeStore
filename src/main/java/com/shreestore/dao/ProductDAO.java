package com.shreestore.dao;

import java.util.List;
import com.shreestore.model.Product;

public interface ProductDAO {

    List<Product> getAllProducts();

    Product getProductById(int id);

    List<Product> getProductsByCategory(int categoryId);

    List<Product> searchProducts(String keyword);

    List<Product> filterProducts(double minPrice, double maxPrice);

    List<Product> filterProductsByCategoryAndPrice(int categoryId, double minPrice, double maxPrice);
}