<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="com.shreestore.model.OrderItem"%>
<%@ page import="com.shreestore.model.Order"%>
<%
    List<OrderItem> items = (List<OrderItem>) request.getAttribute("items");
    Order order           = (Order) request.getAttribute("order");
    Double totalAttr      = (Double) request.getAttribute("total");
    double total          = totalAttr != null ? totalAttr : 0.0;
    String status         = (order != null && order.getStatus() != null)
                                ? order.getStatus().toLowerCase() : "pending";
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order Details - ShreeStore</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<jsp:include page="navbar.jsp"/>

<div class="page-wrapper">
    <div class="container">

        <div class="section-header">
            <a href="orders" class="back-link">← Back to Orders</a>
            <h2>Order Details</h2>
            <p>View your ordered products and summary</p>
        </div>

        <div class="order-details-layout">

            <!-- ITEMS -->
            <div class="order-items-section">

                <% if (items != null && !items.isEmpty()) {
                    for (OrderItem item : items) { %>
                <div class="order-item-card">

                    <div class="order-item-image">
                        <img src="<%= item.getImageUrl() %>" alt="<%= item.getProductName() %>">
                    </div>

                    <div class="order-item-info">
                        <h3><%= item.getProductName() %></h3>
                        <p class="item-meta">Size: <span><%= item.getSize() %></span></p>
                        <p class="item-meta">Qty: <span><%= item.getQuantity() %></span></p>
                    </div>

                    <div class="order-item-price">
                        <div class="price-label">Unit Price</div>
                        <div class="price-value">₹<%= String.format("%.0f", item.getPrice()) %></div>
                        <br>
                        <div class="price-value">Total : ₹<%= String.format("%.0f", item.getPrice() * item.getQuantity()) %> </div>
                    </div>

                </div>
                <% } } else { %>
                <div class="empty-state">
                    <p>No items found for this order.</p>
                </div>
                <% } %>

            </div>

            <!-- ORDER SUMMARY -->
            <% if (order != null) { %>
            <div class="order-summary">

                <h3>Order Summary</h3>

                <div class="summary-row">
                    <span>Order ID</span>
                    <span>#<%= order.getId() %></span>
                </div>
                <div class="summary-row">
                    <span>Date</span>
                    <span><%= order.getFormattedDate() %></span>
                </div>
                <div class="summary-row">
                    <span>Status</span>
                    <span class="status-badge status-<%= status %>"><%= order.getStatus() %></span>
                </div>
                <div class="summary-row">
                    <span>Shipping</span>
                    <span class="free">Free</span>
                </div>
                <div class="summary-total">
                    <span>Total</span>
                    <span>₹<%= String.format("%.0f", total) %></span>
                </div>

                <a href="orders" class="btn-secondary">Back to Orders</a>
                <a href="products" class="btn-primary">Continue Shopping</a>

            </div>
            <% } %>

        </div>
    </div>
</div>

</body>
</html>
