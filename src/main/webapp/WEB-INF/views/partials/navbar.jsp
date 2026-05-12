<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">

<nav class="navbar">
    <div class="container">
        <div class="nav-wrapper">

            <!-- LOGO -->
            <a href="products" class="logo">
                Shree<span>Store</span>
            </a>

            <!-- SEARCH -->
            <div class="search-box">
                <form action="products" method="get" class="search-form">
                    <input type="text"
                           name="search"
                           placeholder="Search products..."
                           autocomplete="off">
                    <button type="submit" aria-label="Search">
                        <svg viewBox="0 0 24 24" xmlns="http://www.w3.org/2000/svg">
                            <circle cx="11" cy="11" r="7"/>
                            <line x1="16.5" y1="16.5" x2="22" y2="22"/>
                        </svg>
                    </button>
                </form>
            </div>

            <!-- NAV LINKS -->
            <div class="nav-links">
                <a href="products">Home</a>
                <a href="cart">Cart</a>
                <a href="orders">Orders</a>
                <a href="logout">Logout</a>
            </div>

        </div>
    </div>
</nav>
