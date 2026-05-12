package com.shreestore.dao;

import java.util.List;
import com.shreestore.model.ProductVariant;

public interface ProductVariantDAO {

    List<ProductVariant> getVariantsByProductId(int productId);
    void reduceStock(int productId, String size, int quantity);
    int getStock(int productId, String size);
}