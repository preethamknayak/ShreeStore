<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="com.shreestore.model.Cart"%>
<%
    List<Cart> cartItems = (List<Cart>) request.getAttribute("cartItems");
    double total = 0;
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Your Cart - ShreeStore</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<jsp:include page="navbar.jsp"/>

<div class="page-wrapper">
    <div class="container">

        <div class="section-header">
            <h2>Your Shopping Cart</h2>
            <p>Review your selected products</p>
        </div>

        <% if (cartItems != null && !cartItems.isEmpty()) { %>

        <div class="cart-layout">

            <!-- CART ITEMS -->
            <div class="cart-items">
                <% for (Cart c : cartItems) {
                    double subtotal = c.getPrice() * c.getQuantity();
                    total += subtotal;
                %>
                <div class="cart-card">

                    <div class="cart-image">
                        <img src="<%= c.getImageUrl() %>" alt="<%= c.getProductName() %>">
                    </div>

                    <div class="cart-info">
                        <h3><%= c.getProductName() %></h3>
                        <p class="cart-size">Size: <span><%= c.getSize() %></span></p>
                        <p class="cart-price">₹<%= String.format("%.0f", c.getPrice()) %></p>
                    </div>

                    <div class="cart-quantity">
                        <form action="update-cart" method="post">
                            <input type="hidden" name="cartId" value="<%= c.getId() %>">
                            <input type="number" name="quantity"
                                   value="<%= c.getQuantity() %>" min="1">
                            <button type="submit">Update</button>
                        </form>
                    </div>

                    <div class="cart-subtotal">
                        <span class="subtotal-label">Subtotal</span>
                        <span class="subtotal-value">₹<%= String.format("%.0f", subtotal) %></span>
                    </div>

                    <div class="cart-remove">
                        <a href="remove-cart?id=<%= c.getId() %>">Remove</a>
                    </div>

                </div>
                <% } %>
            </div>

            <!-- ORDER SUMMARY -->
            <div class="cart-summary">
                <h3>Order Summary</h3>

                <div class="summary-row">
                    <span>Subtotal</span>
                    <span>₹<%= String.format("%.0f", total) %></span>
                </div>
                <div class="summary-row">
                    <span>Shipping</span>
                    <span class="free">Free</span>
                </div>
                <div class="summary-total">
                    <span>Total</span>
                    <span>₹<%= String.format("%.0f", total) %></span>
                </div>

                <a href="checkout" class="btn-primary">Proceed to Checkout</a>
                <a href="products" class="btn-secondary">Continue Shopping</a>
            </div>

        </div>

        <% } else { %>

        <!-- EMPTY STATE -->
        <div class="empty-cart">
            <p>🛍️</p>
            <h3>Your cart is empty</h3>
            <p>Add products to continue shopping</p>
            <a href="products" class="btn-primary">Continue Shopping</a>
        </div>

        <% } %>

    </div>
</div>

</body>
</html>
