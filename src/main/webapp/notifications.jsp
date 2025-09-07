<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>🔔 Notifications – BookBuddy</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f9fafc;
        }
        .notification-box {
            background-color: #ffffff;
            border-left: 5px solid #4ca1af;
            padding: 15px 20px;
            margin-bottom: 15px;
            border-radius: 6px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.08);
        }
        .notification-box strong {
            color: #2c3e50;
        }
    </style>
</head>
<body>

<jsp:include page="include/navbarStudent.jspf" />

<div class="container mt-5">
    <h3 class="mb-4 text-center">🔔 Student Notifications</h3>

    <!-- Welcome Message -->
    <div class="notification-box text-success">
        👋 Welcome back, <strong>BookBuddy</strong> user! Keep exploring new books and grow your knowledge. 📚
    </div>

    <!-- Survey Message -->
    <div class="notification-box text-primary">
        📝 <strong>Survey:</strong> Tell us your top 3 favorite books this month and get a surprise gift! 🎁 <a href="#">Take Survey</a>
    </div>

    <!-- Reading Tip -->
    <div class="notification-box text-info">
        💡 <strong>Tip:</strong> Did you know? Reading just 20 minutes a day can improve your memory and vocabulary!
    </div>

    <!-- Book Arrival -->
    <div class="notification-box text-primary">
        📘 <strong>New Arrival:</strong> "Advanced Java Programming" is now available in the library. <a href="viewAvailableBooks">Borrow now</a>
    </div>

    <!-- Reminder -->
    <!-- <div class="notification-box text-warning">
        🔁 Reminder: You can borrow a maximum of 5 books at a time. Make sure to return on time.
    </div> -->

    <!-- Overdue Alert -->
    <div class="notification-box text-danger">
        ⏰ <strong>Notice:</strong> Late returns may lead to penalties. Always return books before the due date!
    </div>

    <!-- Library Update -->
    <div class="notification-box text-secondary">
        🔧 <strong>System Update:</strong> Library maintenance scheduled for 14th July (Sunday) from 10 AM – 1 PM.
    </div>

    <!-- Book Review Prompt -->
    <div class="notification-box text-info">
        🌟 <strong>Feedback:</strong> Love a book? <a href="#">Submit a quick review</a> and help others choose!
    </div>

    <div class="text-center mt-4">
        <a href="studentDashboard.jsp" class="btn btn-secondary">⬅ Back to Dashboard</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
