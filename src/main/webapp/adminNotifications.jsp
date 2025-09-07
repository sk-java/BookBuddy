<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>🔔 Admin Notifications – BookBuddy</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f5f6f8;
        }

        .notification-box {
            background-color: #fff;
            border-left: 5px solid #2c3e50;
            padding: 15px 20px;
            margin-bottom: 15px;
            border-radius: 8px;
            box-shadow: 0 2px 6px rgba(0, 0, 0, 0.05);
        }

        .notification-box strong {
            color: #2c3e50;
        }

        .notification-box a {
            text-decoration: underline;
        }
    </style>
</head>
<body>

<jsp:include page="include/navbar.jspf" />

<div class="container mt-5">
    <h3 class="mb-4 text-center">🔔 Admin Notifications</h3>

    <!-- Dummy Notifications -->
    <div class="notification-box text-success">
        ✅ <strong>New Book Added:</strong> "Java Complete Reference" has been successfully added to the library.
    </div>

    <div class="notification-box text-warning">
        ⚠️ <strong>Low Stock Alert:</strong> Only 2 copies left of "DSA Made Easy". Consider restocking soon.
    </div>

    <div class="notification-box text-info">
        👤 <strong>New Student Registered:</strong> A new student account was created: <em>Ravi Kumar (ID: 105)</em>.
    </div>

    <div class="notification-box text-primary">
        📚 <strong>Book Returned:</strong> Student <em>Anjali Verma</em> has returned "Operating Systems" on time.
    </div>

    <div class="notification-box text-danger">
        ❌ <strong>Overdue Notice:</strong> 3 students have not returned books beyond due date. <a href="overdueReport.jsp">View Report</a>
    </div>

    <div class="notification-box text-secondary">
        🔧 <strong>System Maintenance:</strong> Scheduled for 15th July from 11:00 AM – 1:00 PM. Services may be interrupted.
    </div>

    <div class="notification-box text-info">
        📢 <strong>Suggestion Received:</strong> A student requested to add more books on Artificial Intelligence.
    </div>

    <div class="notification-box text-primary">
        📝 <strong>Feedback Summary:</strong> 8 students rated the library service as Excellent this week! <a href="#">View All Feedback</a>
    </div>

    <div class="text-center mt-4">
        <a href="adminDashboard.jsp" class="btn btn-secondary">⬅ Back to Dashboard</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
    