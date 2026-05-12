<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.shreestore.model.Product" %>
<%
    List<Product> products = (List<Product>) request.getAttribute("products");
    String search = request.getParameter("search");
    String category = request.getParameter("category");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Products - ShreeStore</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<jsp:include page="navbar.jsp" />

<section class="products-page">
    <div class="container">
        <div class="products-layout">

            <!-- SIDEBAR -->
            <aside class="sidebar">
                <h3>Categories</h3>
                <ul class="category-list">
                    <li><a href="products" <%= (category == null) ? "class=\"active\"" : "" %>>All Products</a></li>
                    <li><a href="products?category=1" <%= "1".equals(category) ? "class=\"active\"" : "" %>>Men</a></li>
                    <li><a href="products?category=2" <%= "2".equals(category) ? "class=\"active\"" : "" %>>Women</a></li>
                    <li><a href="products?category=3" <%= "3".equals(category) ? "class=\"active\"" : "" %>>Kids</a></li>
                </ul>
            </aside>

            <!-- PRODUCTS -->
            <div class="products-content">

                <div class="section-header">
                    <h2><%= (search != null && !search.isBlank()) ? "Results for \"" + search + "\"" : "Trending Fashion" %></h2>
                    <p><%= (search != null && !search.isBlank()) ? (products != null ? products.size() : 0) + " products found" : "Discover premium styles for every category" %></p>
                </div>

                <div class="products-grid">
                    <% if (products != null && !products.isEmpty()) {
                        for (Product p : products) { %>
                    <div class="product-card">
                        <div class="product-image">
                            <img src="<%= p.getImage() %>" alt="<%= p.getName() %>">
                        </div>
                        <div class="product-info">
                            <h3><%= p.getName() %></h3>
                            <p class="product-price">₹<%= String.format("%.0f", p.getPrice()) %></p>
                            <a href="product-details?id=<%= p.getId() %>" class="btn-view">View Product</a>
                        </div>
                    </div>
                    <% } } else { %>
                    <div class="empty-state">
                        <p>No products found.</p>
                    </div>
                    <% } %>
                </div>

            </div>
        </div>
    </div>
</section>

</body>
</html>
