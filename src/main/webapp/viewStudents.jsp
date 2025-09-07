<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.nit.bean.StudentBean" %>
<jsp:include page="include/navbar.jspf" />

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registered Students – BookBuddy Admin</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background-color: #f8f9fa;
        }
    </style>
</head>
<body>
<div class="container mt-5">
    <h3 class="mb-4 text-center">👥 Registered Students</h3>

    <table class="table table-bordered table-striped text-center">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Full Name</th>
                <th>Email</th>
                <th>Phone</th>
            </tr>
        </thead>
        <tbody>
        <%
            List<StudentBean> students = (List<StudentBean>) request.getAttribute("students");
            if (students != null && !students.isEmpty()) {
                for (StudentBean s : students) {
        %>
            <tr>
                <td><%= s.getStudentId() %></td>
                <td><%= s.getFirstName() %> <%= s.getLastName() %></td>
                <td><%= s.getEmail() %></td>
                <td><%= s.getPhone() %></td>
            </tr>
        <%
                }
            } else {
        %>
            <tr><td colspan="4" class="text-muted">No students found.</td></tr>
        <%
            }
        %>
        </tbody>
    </table>

    <div class="text-center">
        <a href="adminDashboard.jsp" class="btn btn-secondary">⬅ Back to Dashboard</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
