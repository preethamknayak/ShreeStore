<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="com.shreestore.model.Cart"%>
<%@ page import="com.shreestore.model.User"%>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
    List<Cart> cartItems = (List<Cart>) request.getAttribute("cartItems");
    Double totalAttr = (Double) request.getAttribute("total");
    double total = (totalAttr != null) ? totalAttr : 0.0;
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Checkout - ShreeStore</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<jsp:include page="navbar.jsp"/>

<div class="page-wrapper">
    <div class="container">

        <div class="section-header">
            <h2>Checkout</h2>
            <p>Complete your order securely</p>
        </div>

        <div class="checkout-layout">

            <!-- LEFT: DELIVERY + PAYMENT -->
            <div class="checkout-left">

                <!-- DELIVERY -->
                <div class="checkout-card">
                    <h3>Delivery Details</h3>
                    <div class="form-grid">

                        <div class="form-group">
                            <label>Full Name</label>
                            <input type="text" value="<%= user.getName() %>" readonly>
                        </div>

                        <div class="form-group">
                            <label>Email Address</label>
                            <input type="email" value="<%= user.getEmail() %>" readonly>
                        </div>

                        <div class="form-group">
                            <label>Phone Number</label>
                            <input type="text" value="<%= user.getPhone() %>" readonly>
                        </div>

                        <div class="form-group full-width">
                            <label>Delivery Address</label>
                            <textarea readonly><%= user.getAddressLine() %></textarea>
                        </div>

                    </div>
                </div>

                <!-- PAYMENT -->
                <div class="checkout-card">
                    <h3>Payment Method</h3>
                    <div class="payment-options">

                        <label class="payment-option">
                            <input type="radio" name="payment" value="cod" checked>
                            <span>Cash on Delivery</span>
                        </label>

                        <label class="payment-option">
                            <input type="radio" name="payment" value="upi">
                            <span>UPI Payment</span>
                        </label>

                        <label class="payment-option">
                            <input type="radio" name="payment" value="card">
                            <span>Credit / Debit Card</span>
                        </label>

                    </div>
                </div>

            </div>

            <!-- RIGHT: ORDER SUMMARY -->
            <div class="checkout-right">
                <div class="checkout-summary">

                    <h3>Order Summary</h3>

                    <div class="checkout-items">
                        <% if (cartItems != null) {
                            for (Cart c : cartItems) { %>
                        <div class="checkout-item">
                            <div class="checkout-item-image">
                                <img src="<%= c.getImageUrl() %>" alt="<%= c.getProductName() %>">
                            </div>
                            <div class="checkout-item-info">
                                <h4><%= c.getProductName() %></h4>
                                <p>Qty: <%= c.getQuantity() %> &nbsp;·&nbsp; Size: <%= c.getSize() %></p>
                            </div>
                            <div class="checkout-item-price">
                                ₹<%= String.format("%.0f", c.getPrice() * c.getQuantity()) %>
                            </div>
                        </div>
                        <% } } %>
                    </div>

                    <div class="summary-row">
                        <span>Subtotal</span>
                        <span>₹<%= String.format("%.0f", total) %></span>
                    </div>
                    <div class="summary-row">
                        <span>Shipping</span>
                        <span class="free">Free</span>
                    </div>
                    <div class="checkout-total">
                        <span>Total</span>
                        <span>₹<%= String.format("%.0f", total) %></span>
                    </div>

                    <form action="place-order" method="post">
                        <button type="submit" class="btn-primary">Place Order</button>
                    </form>

                </div>
            </div>

        </div>
    </div>
</div>

</body>
</html>
