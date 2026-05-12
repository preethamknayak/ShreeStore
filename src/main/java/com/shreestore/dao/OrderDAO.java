package com.shreestore.dao;

import java.util.List;
import com.shreestore.model.Order;
import com.shreestore.model.OrderItem;

public interface OrderDAO {

    int createOrder(Order order);

    boolean addOrderItem(OrderItem item);

    List<Order> getOrdersByUserId(int userId);

    List<OrderItem> getOrderItemsByOrderId(int orderId);
    
}