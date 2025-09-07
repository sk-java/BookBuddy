<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>BookBuddy Admin Login</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background: linear-gradient(45deg, #2c3e50, #4ca1af);
            min-height: 100vh;
        }

        .login-card {
            width: 400px;
            background-color: #fff;
            border-radius: 12px;
            padding: 30px;
            box-shadow: 0 0 25px rgba(0, 0, 0, 0.2);
            transition: transform 0.3s ease;
        }

        .login-card:hover {
            transform: translateY(-5px);
        }

        .btn-fancy {
            color: #fff;
            background-image: linear-gradient(45deg, #2c3e50, #4ca1af);
            border: none;
            font-weight: 500;
            transition: all 0.3s ease;
            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.2);
        }

        .btn-fancy:hover {
            transform: scale(1.05);
            background-image: linear-gradient(45deg, #4ca1af, #2c3e50);
            box-shadow: 0 6px 20px rgba(0, 0, 0, 0.3);
        }

        .form-label {
            font-weight: 500;
        }
    </style>
</head>
<body class="d-flex justify-content-center align-items-center">

<%
    String successMsg = (String) request.getAttribute("successMsg");
    String errorMsg = (String) request.getAttribute("errorMsg");
%>

<div class="login-card">
    <h3 class="text-center mb-3 text-primary">👤 Admin Login</h3>

    <% if (successMsg != null) { %>
        <div class="alert alert-success text-center"><%= successMsg %></div>
    <% } else if (errorMsg != null) { %>
        <div class="alert alert-danger text-center"><%= errorMsg %></div>
    <% } %>

    <form action="log" method="post">
        <div class="mb-3">
            <label for="name" class="form-label">Admin Username</label>
            <input type="text" name="name" id="name" class="form-control" required autofocus>
        </div>

        <div class="mb-3">
            <label for="password" class="form-label">Admin Password</label>
            <input type="password" name="password" id="password" class="form-control" required>
        </div>

        <button type="submit" class="btn btn-fancy w-100">Login</button>

        <a href="adminRegister.jsp" class="btn btn-link d-block text-center mt-3">
            New Admin? Register
        </a>
        <a href="home.html" class="d-block text-center text-decoration-none mt-2 text-secondary">
    ⬅️ Back to Home
</a>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
