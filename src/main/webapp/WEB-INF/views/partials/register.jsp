<%@ page contentType="text/html;charset=UTF-8" %>
<%
    if (session.getAttribute("user") != null) {
        response.sendRedirect("products");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register - ShreeStore</title>
   <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<div class="login-container">
    <div class="form-box">
        <h2>Create Account</h2>

        <% String error = (String) request.getAttribute("error");
           if (error != null) { %>
            <p class="error"><%= error %></p>
        <% } %>

        <form action="<%= request.getContextPath() %>/register" method="post" onsubmit="handleSubmit(this)">

            <input type="text"     name="name"     placeholder="Full Name" autocomplete="name"           autofocus required>
            <input type="email"    name="email"    placeholder="Email"     autocomplete="email"                    required>
            <input type="password" name="password" placeholder="Password"  autocomplete="new-password"             required>
            <input type="tel"      name="phone"    placeholder="Phone"     autocomplete="tel"                      required>
            <input type="text"     name="address"  placeholder="Address"   autocomplete="street-address"           required>
            <input type="text"     name="city"     placeholder="City"      autocomplete="address-level2"           required>
            <input type="text"     name="pincode"  placeholder="Pincode"   autocomplete="postal-code"              required>

            <button type="submit" id="registerBtn">Register</button>

        </form>

        <p>Already have an account? <a href="login.jsp">Login</a></p>
    </div>
</div>

<script>
    function handleSubmit(form) {
        document.getElementById('registerBtn').disabled = true;
    }
</script>

</body>
</html>
