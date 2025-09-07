<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.nit.bean.BookBean" %>

<%
    List<BookBean> books = (List<BookBean>) request.getAttribute("books");
    List<Integer> borrowedBookIds = (List<Integer>) request.getAttribute("borrowedBookIds");
    if (borrowedBookIds == null) borrowedBookIds = new ArrayList<>();

    Integer borrowedBookId = (Integer) session.getAttribute("successBookId");
    session.removeAttribute("successBookId");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>📖 Available Books – BookBuddy</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f8f9fa;
        }

        .table td, .table th {
            vertical-align: middle;
        }

        .btn[disabled] {
            cursor: not-allowed;
        }
    </style>
</head>
<body>

<!-- Fixed Navbar -->
<jsp:include page="include/navbarStudent.jspf" />

<div class="container mt-4">
    <h3 class="mb-4 text-center">📖 Available Books</h3>

    <% if (books == null || books.isEmpty()) { %>
        <div class="alert alert-info text-center">No books available at the moment.</div>
    <% } else { %>
        <div class="table-responsive">
        <table class="table table-bordered table-striped shadow-sm">
            <thead class="table-dark text-center">
                <tr>
                    <th>S.No</th>
                    <th>Book Name</th>
                    <th>Author</th>
                    <th>Price</th>
                    <th>Quantity</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
            <%
                int count = 1;
                for (BookBean book : books) {
                    int bookId = book.getBookId();
                    boolean alreadyBorrowed = borrowedBookIds.contains(bookId);
            %>
                <tr class="text-center">
                    <td><%= count++ %></td>
                    <td><%= book.getBookName() %></td>
                    <td><%= book.getAuthorName() %></td>
                    <td>₹<%= book.getBookPrice() %></td>
                    <td><%= book.getBookQuantity() %></td>
                    <td>
                        <form action="borrowBook" method="post">
                            <input type="hidden" name="bookid" value="<%= bookId %>" />
                            <button type="submit" class="btn btn-sm btn-success"
                                <%= (book.getBookQuantity() == 0 || alreadyBorrowed) ? "disabled" : "" %>>
                                <%= alreadyBorrowed ? "Borrowed" : "Borrow" %>
                            </button>
                        </form>
                    </td>
                </tr>
            <% } %>
            </tbody>
        </table>
        </div>
    <% } %>
</div>

<!-- ✅ Bootstrap Modal for success -->
<% if (borrowedBookId != null) { %>
<div class="modal fade" id="borrowModal" tabindex="-1" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content text-center">
            <div class="modal-header bg-success text-white">
                <h5 class="modal-title">Book Borrowed</h5>
            </div>
            <div class="modal-body">
                🎉 Book with ID <strong><%= borrowedBookId %></strong> has been borrowed successfully!
            </div>
            <div class="modal-footer">
                <a href="viewAvailableBooks" class="btn btn-primary">OK</a>
            </div>
        </div>
    </div>
</div>
<% } %>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

<!-- Auto-show modal if book is borrowed -->
<script>
    window.onload = function () {
        var modalEl = document.getElementById("borrowModal");
        if (modalEl) {
            var modal = new bootstrap.Modal(modalEl);
            modal.show();
        }
    };
</script>
</body>
</html>
