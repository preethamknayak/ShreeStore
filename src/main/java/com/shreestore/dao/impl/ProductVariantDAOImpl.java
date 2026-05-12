package com.shreestore.dao.impl;

import com.shreestore.dao.ProductVariantDAO;
import com.shreestore.model.ProductVariant;
import com.shreestore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductVariantDAOImpl implements ProductVariantDAO {

    private Connection conn;

    public ProductVariantDAOImpl() {
        conn = DBConnection.getConnection();
    }

    @Override
    public List<ProductVariant> getVariantsByProductId(int productId) {

        List<ProductVariant> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM product_variants WHERE product_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ProductVariant v = new ProductVariant();

                v.setId(rs.getInt("id"));
                v.setProductId(rs.getInt("product_id"));
                v.setSize(rs.getString("size"));
                v.setStock(rs.getInt("stock"));

                list.add(v);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
    
    @Override
    public void reduceStock(int productId,
                            String size,
                            int quantity) {

        try {

            String sql =
                "UPDATE product_variants " +
                "SET stock = stock - ? " +
                "WHERE product_id=? AND size=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, quantity);
            ps.setInt(2, productId);
            ps.setString(3, size);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public int getStock(int productId, String size) {

        int stock = 0;

        try {

            String sql =
                "SELECT stock FROM product_variants " +
                "WHERE product_id=? AND size=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, productId);
            ps.setString(2, size);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                stock = rs.getInt("stock");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return stock;
    }
}