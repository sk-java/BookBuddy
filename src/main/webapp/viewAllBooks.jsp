<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.nit.bean.BookBean" %>

<%
    List<BookBean> bookList = (List<BookBean>) request.getAttribute("booklist");
    String msg = (String) request.getAttribute("msg");
    String errorMsg = (String) request.getAttribute("errorMsg");
%>

<!DOCTYPE html>
<html>
<head>
    <title>All Books</title>
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</head>
<body>

<jsp:include page="include/navbar.jspf" />

<div class="container mt-5">
    <div class="card shadow-lg p-4">
        <h3 class="text-center text-success mb-4">📚 All Available Books</h3>

        <% if (msg != null) { %>
            <div class="alert alert-success text-center"><%= msg %></div>
        <% } %>

        <% if (errorMsg != null) { %>
            <div class="alert alert-danger text-center"><%= errorMsg %></div>
        <% } %>

        <% if (bookList != null && !bookList.isEmpty()) { %>
            <table class="table table-bordered text-center table-hover">
                <thead class="table-light">
                    <tr>
                        <th>Book ID</th>
                        <th>Title</th>
                        <th>Author</th>
                        <th>Price (₹)</th>
                        <th>Quantity</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (BookBean book : bookList) { %>
                        <tr>
                            <td><%= book.getBookId() %></td>
                            <td><%= book.getBookName() %></td>
                            <td><%= book.getAuthorName() %></td>
                            <td><%= book.getBookPrice() %></td>
                            <td><%= book.getBookQuantity() %></td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        <% } else { %>
            <div class="alert alert-info text-center">
                No books found in the database.
            </div>
        <% } %>
    </div>
</div>

</body>
</html>