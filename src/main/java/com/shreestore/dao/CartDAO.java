package com.shreestore.dao;

import java.util.List;
import com.shreestore.model.Cart;

public interface CartDAO {

    boolean addToCart(Cart cart);

    List<Cart> getCartByUserId(int userId);

    boolean updateCartItem(Cart cart);

    boolean removeCartItem(int cartId);

    boolean clearCart(int userId);
    
    void updateQuantity(int cartId, int quantity);
}