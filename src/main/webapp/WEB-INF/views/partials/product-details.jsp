<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.shreestore.model.Product" %>
<%@ page import="com.shreestore.model.ProductVariant" %>
<%@ page import="java.util.List" %>
<%
    Product product = (Product) request.getAttribute("product");
    List<ProductVariant> variants = (List<ProductVariant>) request.getAttribute("variants");
    if (product == null) {
        response.sendRedirect(request.getContextPath() + "/products");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= product.getName() %> - ShreeStore</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<jsp:include page="navbar.jsp"/>

<div class="page-wrapper">
    <div class="container">
        <div class="product-details-layout">

            <!-- LEFT: IMAGE -->
            <div class="product-image-section">
                <div class="product-main-image">
                    <img src="<%= request.getContextPath() %>/<%= product.getImage() %>"
                         alt="<%= product.getName() %>">
                </div>
            </div>

            <!-- RIGHT: INFO -->
            <div class="product-info-section">

                <span class="product-badge">Premium Collection</span>

                <h1 class="product-title"><%= product.getName() %></h1>

                <div class="product-price">₹<%= String.format("%.0f", product.getPrice()) %></div>

                <span class="stock-badge">In Stock</span>

                <div class="product-description">
                    <h3>Description</h3>
                    <p><%= product.getDescription() %></p>
                </div>

                <!-- SIZE -->
                <div class="product-option">
                    <label for="size">Select Size</label>
                    <select name="size" id="size">
                        <option>S</option>
                        <option>M</option>
                        <option>L</option>
                        <option>XL</option>
                    </select>
                </div>

                <!-- QUANTITY -->
                <div class="product-option">
                    <label>Quantity</label>
                    <div class="qty-box">
                        <button type="button" onclick="decreaseQty()" aria-label="Decrease">−</button>
                        <input type="number" id="qty" value="1" min="1" readonly>
                        <button type="button" onclick="increaseQty()" aria-label="Increase">+</button>
                    </div>
                </div>

                <!-- ACTIONS -->
                <div class="product-actions">
                    <form action="add-to-cart" method="post" id="cartForm">
                        <input type="hidden" name="productId" value="<%= product.getId() %>">
                        <input type="hidden" name="size"     id="hiddenSize">
                        <input type="hidden" name="quantity" id="hiddenQty">
                        <button type="submit" class="btn-primary">Add to Cart</button>
                    </form>
                    <a href="checkout" class="btn-secondary">Buy Now</a>
                </div>

            </div>
        </div>
    </div>
</div>

<script>
    function increaseQty() {
        const qty = document.getElementById("qty");
        qty.value = parseInt(qty.value) + 1;
    }

    function decreaseQty() {
        const qty = document.getElementById("qty");
        if (parseInt(qty.value) > 1) qty.value = parseInt(qty.value) - 1;
    }

    document.getElementById("cartForm").addEventListener("submit", function () {
        document.getElementById("hiddenSize").value = document.getElementById("size").value;
        document.getElementById("hiddenQty").value  = document.getElementById("qty").value;
    });
</script>

</body>
</html>
