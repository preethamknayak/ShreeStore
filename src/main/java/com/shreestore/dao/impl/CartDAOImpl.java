package com.shreestore.dao.impl;

import com.shreestore.dao.CartDAO;
import com.shreestore.model.Cart;
import com.shreestore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CartDAOImpl implements CartDAO {

    private Connection conn;

    public CartDAOImpl() {
        conn = DBConnection.getConnection();
    }

    @Override
    public boolean addToCart(Cart cart) {
        boolean status = false;

        try {
            String sql = "INSERT INTO cart(user_id, product_id, size, quantity) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, cart.getUserId());
            ps.setInt(2, cart.getProductId());
            ps.setString(3, cart.getSize());
            ps.setInt(4, cart.getQuantity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public List<Cart> getCartByUserId(int userId) {

        List<Cart> list = new ArrayList<>();

        try {
            String sql = "SELECT c.*, p.name, p.price, p.image_url " +
                         "FROM cart c JOIN products p ON c.product_id = p.id " +
                         "WHERE c.user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Cart c = new Cart();

                c.setId(rs.getInt("id"));
                c.setUserId(rs.getInt("user_id"));
                c.setProductId(rs.getInt("product_id"));
                c.setSize(rs.getString("size"));
                c.setQuantity(rs.getInt("quantity"));

                // NEW DATA
                c.setProductName(rs.getString("name"));
                c.setPrice(rs.getDouble("price"));
                c.setImageUrl(rs.getString("image_url"));

                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public boolean updateCartItem(Cart cart) {
        boolean status = false;

        try {
            String sql = "UPDATE cart SET quantity=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, cart.getQuantity());
            ps.setInt(2, cart.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean removeCartItem(int cartId) {
        boolean status = false;

        try {
            String sql = "DELETE FROM cart WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, cartId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean clearCart(int userId) {
        boolean status = false;

        try {
            String sql = "DELETE FROM cart WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, userId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
    
    @Override
    public void updateQuantity(int cartId, int quantity) {

        try {

            String sql =
                    "UPDATE cart SET quantity=? WHERE id=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setInt(1, quantity);
            ps.setInt(2, cartId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}