<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="com.shreestore.model.Order"%>
<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Orders - ShreeStore</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<jsp:include page="navbar.jsp"/>

<div class="page-wrapper">
    <div class="container">

        <div class="section-header">
            <h2>My Orders</h2>
            <p>Track and manage your orders</p>
        </div>

        <% if (orders != null && !orders.isEmpty()) { %>

        <div class="orders-list">
            <% for (Order o : orders) {
                String status = o.getStatus() != null ? o.getStatus().toLowerCase() : "pending";
            %>
            <div class="order-card">

                <div class="order-left">
                    <div class="order-id">Order #<%= o.getId() %></div>
                    <div class="order-date"><%= o.getFormattedDate() %></div>
                </div>

                <div class="order-mid">
                    <div class="order-label">Total</div>
                    <div class="order-total">₹<%= String.format("%.0f", o.getTotalAmount()) %></div>
                </div>

                <div class="order-status">
                    <span class="status-badge status-<%= status %>">
                        <%= o.getStatus() %>
                    </span>
                </div>

                <div class="order-action">
                    <a href="order-details?id=<%= o.getId() %>" class="btn-view">View Details</a>
                </div>

            </div>
            <% } %>
        </div>

        <% } else { %>

        <div class="empty-orders">
            <p>📦</p>
            <h3>No Orders Yet</h3>
            <p>You haven't placed any orders yet. Start shopping!</p>
            <a href="products" class="btn-primary">Start Shopping</a>
        </div>

        <% } %>

    </div>
</div>

</body>
</html>
