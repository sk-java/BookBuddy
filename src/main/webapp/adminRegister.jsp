<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>BookBuddy – Admin Registration</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background: linear-gradient(45deg, #2c3e50, #4ca1af);
            min-height: 100vh;
        }

        .register-card {
            width: 450px;
            background-color: #fff;
            border-radius: 12px;
            padding: 30px;
            box-shadow: 0 0 25px rgba(0, 0, 0, 0.2);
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
    String error = (String) request.getAttribute("error");
    String success = (String) request.getAttribute("success");
%>

<div class="register-card">
    <h4 class="text-center text-primary mb-3">👤 Admin Registration</h4>

    <% if (error != null) { %>
        <div class="alert alert-danger text-center"><%= error %></div>
    <% } else if (success != null) { %>
        <div class="alert alert-success text-center"><%= success %></div>
    <% } %>

    <form action="register" method="post">
        <div class="mb-3">
            <label for="name" class="form-label">Username</label>
            <input type="text" name="name" id="name" class="form-control" required>
        </div>

        <div class="mb-3">
            <label for="password" class="form-label">Password</label>
            <input type="password" name="password" id="password" class="form-control" required>
        </div>

        <div class="mb-3">
            <label for="fName" class="form-label">First Name</label>
            <input type="text" name="fName" id="fName" class="form-control" required>
        </div>

        <div class="mb-3">
            <label for="lName" class="form-label">Last Name</label>
            <input type="text" name="lName" id="lName" class="form-control" required>
        </div>

        <div class="mb-3">
            <label for="email" class="form-label">Email ID</label>
            <input type="email" name="email" id="email" class="form-control" required>
        </div>

        <div class="mb-3">
            <label for="phNo" class="form-label">Phone Number</label>
            <input type="text" name="phNo" id="phNo" class="form-control" required>
        </div>

        <button type="submit" class="btn btn-fancy w-100">Register</button>

        <a href="adminLogin.jsp" class="btn btn-link d-block text-center mt-3">
            Already Registered? Login
        </a>
        <a href="home.html" class="d-block text-center text-decoration-none mt-2 text-secondary">
    ⬅️ Back to Home
</a>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
