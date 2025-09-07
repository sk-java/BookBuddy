<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>BookBuddy – Student Registration</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background: linear-gradient(45deg, #2c3e50, #4ca1af);
            min-height: 100vh;
        }

        .register-card {
            width: 460px;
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
        }

        .btn-fancy:hover {
            transform: scale(1.05);
            background-image: linear-gradient(45deg, #4ca1af, #2c3e50);
        }
    </style>
</head>
<body class="d-flex justify-content-center align-items-center">

<%
    String error = (String) request.getAttribute("error");
    String success = (String) request.getAttribute("success");
%>

<div class="register-card">
    <h4 class="text-center text-primary mb-3">👨🏻‍🎓 Student Registration</h4>

    <% if (error != null) { %>
        <div class="alert alert-danger text-center"><%= error %></div>
    <% } else if (success != null) { %>
        <div class="alert alert-success text-center"><%= success %></div>
    <% } %>

    <form action="studentRegister" method="post">
        <div class="mb-3">
            <label class="form-label">First Name</label>
            <input type="text" name="firstName" id="firstName" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Last Name</label>
            <input type="text" name="lastName" id="lastName" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Full Name</label>
            <input type="text" name="fullName" id="fullName" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" name="email" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Phone</label>
            <input type="text" name="phone" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Password</label>
            <input type="password" name="password" class="form-control" required>
        </div>

        <button type="submit" class="btn btn-fancy w-100">Register</button>

        <a href="studentLogin.jsp" class="btn btn-link d-block text-center mt-3">
            Already Registered? Login
        </a>
        <a href="<%=request.getContextPath()%>/home.html" class="d-block text-center text-decoration-none mt-2 text-secondary">
            ⬅️ Back to Home
        </a>
    </form>
</div>

</body>
</html>
