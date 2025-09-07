<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.nit.bean.BookBean" %>
<%
    List<BookBean> bookList = (List<BookBean>) request.getAttribute("booklist");
    BookBean selectedBook = (BookBean) request.getAttribute("selectedBook");

    // Get msg from either attribute (forward) or parameter (redirect)
    String msg = (String) request.getAttribute("msg");
    if (msg == null) {
        msg = request.getParameter("msg");
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Update Book</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>

<!-- Reusable Navbar -->
<jsp:include page="include/navbar.jspf" />

<div class="container mt-5">
    <div class="card p-4 shadow-lg border border-warning">
        <h3 class="text-center text-warning mb-4">✏️ Update Book</h3>

        <!-- Book Selection Dropdown -->
        <form action="updateBook" method="get" class="mb-4">
            <div class="mb-3">
                <label class="form-label">Select Book</label>
                <select name="bookid" class="form-select" onchange="this.form.submit()" required>
                    <option disabled <%= (selectedBook == null) ? "selected" : "" %>>-- Select Book ID --</option>
                    <%
                        if (bookList != null && !bookList.isEmpty()) {
                            for (BookBean book : bookList) {
                    %>
                    <option value="<%= book.getBookId() %>" 
                        <%= (selectedBook != null && selectedBook.getBookId() == book.getBookId()) ? "selected" : "" %>>
                        <%= book.getBookId() %> - <%= book.getBookName() %>
                    </option>
                    <%
                            }
                        } else {
                    %>
                    <option disabled>No books available</option>
                    <%
                        }
                    %>
                </select>
            </div>
        </form>

        <!-- Update Book Form -->
        <% if (selectedBook != null) { %>
        <form action="updateBook" method="post">
            <input type="hidden" name="bookId" value="<%= selectedBook.getBookId() %>" />
            <div class="mb-3">
                <label>Book Name</label>
                <input type="text" name="bookName" value="<%= selectedBook.getBookName() %>" class="form-control" required />
            </div>
            <div class="mb-3">
                <label>Author Name</label>
                <input type="text" name="authorName" value="<%= selectedBook.getAuthorName() %>" class="form-control" required />
            </div>
            <div class="mb-3">
                <label>Price</label>
                <input type="number" name="bookPrice" value="<%= selectedBook.getBookPrice() %>" class="form-control" step="0.01" required />
            </div>
            <div class="mb-3">
                <label>Quantity</label>
                <input type="number" name="bookQuantity" value="<%= selectedBook.getBookQuantity() %>" class="form-control" required />
            </div>
            <button type="submit" class="btn btn-primary w-100">💾 Save Changes</button>
        </form>
        <% } %>

        <!-- Bootstrap Modal for Status -->
        <% if (msg != null && !msg.trim().isEmpty()) { %>
        <div class="modal fade" id="msgModal" tabindex="-1" aria-labelledby="msgModalLabel" aria-hidden="true">
            <div class="modal-dialog modal-dialog-centered">
                <div class="modal-content border-success">
                    <div class="modal-header bg-success text-white">
                        <h5 class="modal-title" id="msgModalLabel">✅ Update Status</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                    </div>
                    <div class="modal-body text-center">
                        <%= msg %>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-success" data-bs-dismiss="modal">OK</button>
                    </div>
                </div>
            </div>
        </div>
        <% } %>
    </div>
</div>

<!-- Scripts at the bottom -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<% if (msg != null && !msg.trim().isEmpty()) { %>
<script>
    document.addEventListener('DOMContentLoaded', function () {
        var myModal = new bootstrap.Modal(document.getElementById('msgModal'));
        myModal.show();
    });
</script>
<% } %>
</body>
</html>
