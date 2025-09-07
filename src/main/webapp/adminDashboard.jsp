<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="com.nit.bean.AdminBean"%>

<%
response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); // HTTP 1.1
response.setHeader("Pragma", "no-cache"); // HTTP 1.0
response.setDateHeader("Expires", 0); // Proxies

AdminBean admin = (AdminBean) session.getAttribute("admin");
if (admin == null) {
    response.sendRedirect("adminLogin.jsp");
    return;
}

int totalBooks = (request.getAttribute("totalBooks") != null) ? (int) request.getAttribute("totalBooks") : 0;
int totalStudents = (request.getAttribute("totalStudents") != null) ? (int) request.getAttribute("totalStudents") : 0;
int borrowedBooks = (request.getAttribute("borrowedBooks") != null) ? (int) request.getAttribute("borrowedBooks") : 0;
int overdueBooks = (request.getAttribute("overdueBooks") != null) ? (int) request.getAttribute("overdueBooks") : 0;
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">

<style>
body {
    background-color: #f4f6f8;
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

.card h4 {
    font-weight: bold;
}

.card {
    transition: 0.3s ease-in-out;
}

.card:hover {
    transform: scale(1.02);
}
</style>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</head>
<body>
<jsp:include page="include/navbar.jspf" />

<div class="container py-5">
    <div class="text-center mb-5">
        <h2 class="fw-bold">Welcome, <%= admin.getfName() %> 👋</h2>
    </div>

    <!-- KPI Summary Cards -->
    <div class="row g-4 mb-5">
        <div class="col-md-3">
            <div class="card border-primary text-center shadow-sm">
                <div class="card-body">
                    <h6 class="text-muted">📚 Total Books</h6>
                    <h4 class="text-primary"><%= totalBooks %></h4>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="card border-success text-center shadow-sm">
                <div class="card-body">
                    <h6 class="text-muted">👥 Students</h6>
                    <h4 class="text-success"><%= totalStudents %></h4>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="card border-warning text-center shadow-sm">
                <div class="card-body">
                    <h6 class="text-muted">🔄 Borrowed</h6>
                    <h4 class="text-warning"><%= borrowedBooks %></h4>
                </div>
            </div>
        </div>
        <div class="col-md-3">
            <div class="card border-danger text-center shadow-sm">
                <div class="card-body">
                    <h6 class="text-muted">🔔 Overdue</h6>
                    <h4 class="text-danger"><%= overdueBooks %></h4>
                </div>
            </div>
        </div>
    </div>

    <!-- Action Buttons -->
    <div class="row g-3 text-center">
        <div class="col-md-3">
            <a href="addBook.jsp" class="btn btn-fancy w-100">➕ Add Book</a>
        </div>
        <div class="col-md-3">
            <a href="removeBook" class="btn btn-fancy w-100">🗑️ Remove Book</a>
        </div>
        <div class="col-md-3">
            <a href="updateBook" class="btn btn-fancy w-100">✏️ Update Book</a>
        </div>
        <div class="col-md-3">
            <a href="viewAllBooks" class="btn btn-fancy w-100">📚 View All Books</a>
        </div>
        <div class="col-md-3">
            <a href="viewStudents.jsp" class="btn btn-fancy w-100">👥 View Students</a>
        </div>
        <div class="col-md-3">
            <a href="requests.jsp" class="btn btn-fancy w-100">🔁 Borrow/Return Requests</a>
        </div>
        <div class="col-md-3">
            <a href="adminNotifications.jsp" class="btn btn-fancy w-100">🔔 Notifications</a>
        </div>
        <div class="col-md-3">
            <a href="adminProfile.jsp" class="btn btn-fancy w-100">👤 Admin Profile</a>
        </div>
    </div>
</div>

</body>
</html>
