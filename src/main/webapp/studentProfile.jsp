<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="com.nit.bean.StudentBean"%>

<%
StudentBean student = (StudentBean) session.getAttribute("student");
if (student == null) {
	response.sendRedirect("studentLogin.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile – BookBuddy</title>
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
<style>
body {
	background-color: #f0f2f5;
}

.card {
	max-width: 500px;
	margin: auto;
	margin-top: 100px;
	border-radius: 12px;
	box-shadow: 0 6px 20px rgba(0, 0, 0, 0.1);
}
</style>
</head>
<body>
	<jsp:include page="include/navbarStudent.jspf" />

	<div class="container">
		<div class="card p-4">
			<h4 class="text-center mb-2">👤 Student Profile</h4>
			<p class="text-center text-muted mb-4">Your registered details
				with BookBuddy</p>
			<ul class="list-group list-group-flush">
				<li class="list-group-item"><strong>Student ID:</strong> <%=student.getStudentId()%></li>
				<li class="list-group-item"><strong>Full Name:</strong> <%=student.getFullName()%></li>
				<li class="list-group-item"><strong>Email:</strong> <%=student.getEmail()%></li>
				<li class="list-group-item"><strong>Phone:</strong> <%=student.getPhone()%></li>
			</ul>
			<div class="mt-4 text-center">
				<a href="updateProfile.jsp" class="btn btn-outline-primary me-2">✏️
					Update Profile</a> <a href="changePassword.jsp"
					class="btn btn-outline-danger">🔐 Change Password</a>
			</div>
			<div class="mt-3 text-center">
				<a href="studentDashboard.jsp" class="btn btn-secondary">⬅ Back
					to Dashboard</a>
			</div>
		</div>

	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
