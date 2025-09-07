<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.nit.bean.AdminBean" %>

<%
    AdminBean admin = (AdminBean) session.getAttribute("admin");
    if (admin == null) {
        response.sendRedirect("adminLogin.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Profile – BookBuddy</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background-color: #f0f2f5;
        }
        .profile-card {
            max-width: 500px;
            margin: 80px auto 0;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 6px 20px rgba(0, 0, 0, 0.1);
            background-color: #fff;
        }
        .btn-back {
            margin-top: 20px;
        }
    </style>
</head>
<body>

<jsp:include page="include/navbar.jspf" />

<div class="container">
    <div class="profile-card">
        <h4 class="text-center mb-4">👤 Admin Profile</h4>
        <ul class="list-group list-group-flush">
            <li class="list-group-item"><strong>First Name:</strong> <%= admin.getfName() %></li>
            <li class="list-group-item"><strong>Last Name:</strong> <%= admin.getlName() %></li>
            <li class="list-group-item"><strong>UserID:</strong> <%= admin.getName() %></li>
            <li class="list-group-item"><strong>Email:</strong> <%= admin.getEmail() %></li>
            <li class="list-group-item"><strong>Phone:</strong> <%= admin.getPhNo() %></li>
        </ul>
        <div class="text-center btn-back">
            <a href="adminDashboard.jsp" class="btn btn-secondary">⬅ Back to Dashboard</a>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
