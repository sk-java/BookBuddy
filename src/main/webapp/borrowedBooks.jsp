<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, java.time.*, java.time.format.DateTimeFormatter" %>
<%@ page import="com.nit.bean.StudentBooksBean" %>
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

    List<StudentBooksBean> borrowedList = (List<StudentBooksBean>) request.getAttribute("borrowedBooks");
    String msg = (String) request.getAttribute("msg");

    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Borrowed Books – BookBuddy</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background-color: #f8f9fa;
        }

        .table td, .table th {
            vertical-align: middle;
        }

        .modal-confirm {
            color: #636363;
            width: 400px;
        }

        .modal-confirm .modal-content {
            padding: 20px;
            border-radius: 5px;
            border: none;
        }

        .modal-confirm .modal-header {
            border-bottom: none;
            position: relative;
        }

        .modal-confirm h5 {
            text-align: center;
        }

        .modal-confirm .modal-footer {
            border: none;
            text-align: center;
        }
    </style>
</head>
<body>

<jsp:include page="include/navbarStudent.jspf" />

<div class="container mt-5">
    <h3 class="mb-4 text-center">📚 My Borrowed Books</h3>

    <% if (msg != null) { %>
        <div class="alert alert-info text-center"><%= msg %></div>
    <% } %>

    <table class="table table-bordered table-striped shadow-sm">
        <thead class="table-dark text-center">
            <tr>
                <th>Book Name</th>
                <th>Borrow Date</th>
                <th>Return Due</th>
                <th>Status</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
        <% if (borrowedList != null && !borrowedList.isEmpty()) {
               for (StudentBooksBean book : borrowedList) {
                   LocalDate borrowDate = new java.sql.Date(book.getBorrowdate().getTime()).toLocalDate();
                   LocalDate returnDate = new java.sql.Date(book.getReturndate().getTime()).toLocalDate();
        %>
            <tr class="text-center">
                <td><%= book.getBookName() %></td>
                <td><%= borrowDate.format(formatter) %></td>
                <td><%= returnDate.format(formatter) %></td>
                <td>
                    <span class="<%= "BORROWED".equalsIgnoreCase(book.getStatus()) ? "text-warning fw-bold" : "text-success fw-bold" %>">
                        <%= book.getStatus() %>
                    </span>
                </td>
                <td>
                    <% if ("BORROWED".equalsIgnoreCase(book.getStatus())) { %>
                        <!-- Return Button -->
                        <button type="button" class="btn btn-warning btn-sm" data-bs-toggle="modal" data-bs-target="#confirmReturnModal<%= book.getBookid() %>">
                            Return
                        </button>

                        <!-- Modal -->
                        <div class="modal fade" id="confirmReturnModal<%= book.getBookid() %>" tabindex="-1" aria-labelledby="confirmReturnModalLabel" aria-hidden="true">
                            <div class="modal-dialog modal-dialog-centered">
                                <div class="modal-content modal-confirm">
                                    <form action="returnBook" method="post">
                                        <div class="modal-header">
                                            <h5 class="modal-title">Confirm Return</h5>
                                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                                        </div>
                                        <div class="modal-body text-center">
                                            Are you sure you want to return <strong>"<%= book.getBookName() %>"</strong>?
                                            <input type="hidden" name="bookid" value="<%= book.getBookid() %>">
                                        </div>
                                        <div class="modal-footer">
                                            <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                                            <button type="submit" class="btn btn-primary">Yes, Return</button>
                                        </div>
                                    </form>
                                </div>
                            </div>
                        </div>
                    <% } else { %>
                        <span class="text-success">✔ Returned</span>
                    <% } %>
                </td>
            </tr>
        <%   }
           } else { %>
            <tr>
                <td colspan="5" class="text-center text-muted">You haven't borrowed any books yet.</td>
            </tr>
        <% } %>
        </tbody>
    </table>

    <div class="text-center mt-4">
        <a href="studentDashboard.jsp" class="btn btn-secondary">⬅ Back to Dashboard</a>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
