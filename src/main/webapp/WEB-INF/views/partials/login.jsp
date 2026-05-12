<%@ page contentType="text/html;charset=UTF-8" %>
<%
    if (session.getAttribute("user") != null) {
        response.sendRedirect("products");
        return;
    }
%>
<% String error = (String) request.getAttribute("error");
   if (error != null) { %>
    <p class="error"><%= error %></p>
<% } %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - ShreeStore</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<div class="login-container">
    <div class="form-box">
        <h2>Login</h2>

        <form action="<%= request.getContextPath() %>/login" method="post" onsubmit="handleSubmit(this)">
            <input
                type="email"
                name="email"
                placeholder="Email"
                autocomplete="email"
                autofocus
                required
            >
            <input
                type="password"
                name="password"
                placeholder="Password"
                autocomplete="current-password"
                required
            >
            <button type="submit" id="loginBtn">Login</button>
        </form>

        <p>Don't have an account? <a href="register.jsp">Register</a></p>
    </div>
</div>

<script>
    function handleSubmit(form) {
        document.getElementById('loginBtn').disabled = true;
    }
</script>

</body>
</html>
