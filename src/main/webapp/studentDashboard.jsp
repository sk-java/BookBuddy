<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.nit.bean.StudentBean" %>

<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    StudentBean student = (StudentBean) session.getAttribute("student");
    if (student == null) {
        response.sendRedirect("studentLogin.jsp");
        return;
    }

    int borrowedCount = (request.getAttribute("borrowedCount") != null) ? (int) request.getAttribute("borrowedCount") : 0;
    int overdueCount = (request.getAttribute("overdueCount") != null) ? (int) request.getAttribute("overdueCount") : 0;
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>BookBuddy – Student Dashboard</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

    <style>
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

        body {
            background-color: #f8f9fa;
        }
    </style>
</head>
<body class="p-4">

<jsp:include page="include/navbarStudent.jspf" />

<div class="container mt-5">
    <!-- Welcome Message -->
    <div class="mb-4 text-center">
        <h2>Welcome, <%= student.getFirstName() %>!</h2>
        <%-- <p>
            <strong>Email:</strong> <%= student.getEmail() %> |
            <strong>Phone:</strong> <%= student.getPhone() %>
        </p> --%>
    </div>

    <!-- Summary Cards -->
<%--     <div class="row text-center mb-4">
        <div class="col-md-6">
            <div class="card border-primary shadow-sm">
                <div class="card-body">
                    <h6 class="text-muted">📚 Books Borrowed</h6>
                    <h4 class="text-primary"><%= borrowedCount %></h4>
                </div>
            </div>
        </div>
        <div class="col-md-6">
            <div class="card border-danger shadow-sm">
                <div class="card-body">
                    <h6 class="text-muted">⚠️ Overdue Books</h6>
                    <h4 class="text-danger"><%= overdueCount %></h4>
                </div>
            </div>
        </div>
    </div> --%>

    <!-- Student Actions -->
    <div class="row g-3 text-center">
        <div class="col-md-4">
            <a href="viewAvailableBooks" class="btn btn-fancy w-100">📖 View Available Books</a>
        </div>
        <div class="col-md-4">
            <a href="borrowedBooks" class="btn btn-fancy w-100">📚 My Borrowed Books</a>
        </div>
        <div class="col-md-4">
            <a href="notifications.jsp" class="btn btn-fancy w-100">🔔 Notifications</a>
        </div>
        <div class="col-md-4">
            <a href="studentProfile.jsp" class="btn btn-fancy w-100">👤 My Profile</a>
        </div>
        <div class="col-md-4">
            <form action="logout" method="post">
                <button class="btn btn-danger w-100">🚪 Logout</button>
            </form>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
	