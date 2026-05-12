package com.shreestore.model;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;

public class Order {

    private int id;
    private int userId;
    private double totalAmount;
    private String status;
    private Timestamp orderDate;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Timestamp getOrderDate() { return orderDate; }
    public void setOrderDate(Timestamp orderDate) { this.orderDate = orderDate; }

    // Returns a clean readable date string e.g. "11 May 2026"
    public String getFormattedDate() {
        if (orderDate == null) return "—";
        return new SimpleDateFormat("dd MMM yyyy").format(orderDate);
    }
}