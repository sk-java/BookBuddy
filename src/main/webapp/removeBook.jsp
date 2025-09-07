<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, com.nit.bean.BookBean" %>

<%
    List<BookBean> bookList = (List<BookBean>) request.getAttribute("bookList");
    BookBean bookdetails = (BookBean) request.getAttribute("bookdetails");
    String successMsg = (String) request.getAttribute("successMsg");
    String errorMsg = (String) request.getAttribute("errorMsg");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Remove Book</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>

<jsp:include page="include/navbar.jspf" />

<div class="container mt-5">
    <div class="card shadow-lg p-4">
        <h3 class="text-center text-danger mb-4">🗑️ Remove a Book</h3>

        <!-- Book Selection -->
        <form action="removeBook" method="get">
            <div class="mb-3">
                <label class="form-label">Select Book to Remove</label>
                <select name="bookid" class="form-select" onchange="this.form.submit()" required>
                    <option disabled selected>-- Choose a Book --</option>
                    <% if (bookList != null && !bookList.isEmpty()) {
                        for (BookBean book : bookList) { %>
                            <option value="<%= book.getBookId() %>"
                                <%= (bookdetails != null && book.getBookId() == bookdetails.getBookId()) ? "selected" : "" %>>
                                <%= book.getBookId() %> - <%= book.getBookName() %>
                            </option>
                    <% } } else { %>
                        <option disabled>No books found</option>
                    <% } %>
                </select>
            </div>
        </form>

        <% if (bookdetails != null) { %>
        <div class="mt-5">
            <h5 class="text-center mb-3">📖 Book Details</h5>
            <table class="table table-bordered text-center">
                <thead class="table-light">
                    <tr>
                        <th>Book ID</th>
                        <th>Title</th>
                        <th>Author</th>
                        <th>Price</th>
                        <th>Quantity</th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td><%= bookdetails.getBookId() %></td>
                        <td><%= bookdetails.getBookName() %></td>
                        <td><%= bookdetails.getAuthorName() %></td>
                        <td>₹<%= bookdetails.getBookPrice() %></td>
                        <td><%= bookdetails.getBookQuantity() %></td>
                    </tr>
                </tbody>
            </table>

            <!-- Cart-Like Quantity Removal -->
            <div class="text-center d-flex justify-content-center gap-4 mt-3">
                <!-- Remove Specific Quantity -->
                <form action="removeBook" method="post" class="d-flex align-items-center gap-2">
                    <input type="hidden" name="bookid" value="<%= bookdetails.getBookId() %>">
                    <input type="hidden" name="action" value="adjust">
                    <input type="number" name="quantity" min="1" max="<%= bookdetails.getBookQuantity() %>"
                           value="1" class="form-control w-25 text-center">
                    <button type="submit" class="btn btn-warning">➖ Remove Quantity</button>
                </form>

                <!-- Remove All with Confirmation -->
                <button class="btn btn-danger" data-bs-toggle="modal" data-bs-target="#confirmModal">
                    🗑️ Remove All
                </button>
            </div>
        </div>

        <!-- Confirm Modal -->
        <div class="modal fade" id="confirmModal" tabindex="-1" aria-labelledby="confirmModalLabel" aria-hidden="true">
          <div class="modal-dialog modal-dialog-centered">
            <form action="removeBook" method="post">
                <input type="hidden" name="bookid" value="<%= bookdetails.getBookId() %>">
                <input type="hidden" name="action" value="delete">
                <div class="modal-content">
                  <div class="modal-header bg-danger text-white">
                    <h5 class="modal-title" id="confirmModalLabel">⚠️ Confirm Full Deletion</h5>
                    <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
                  </div>
                  <div class="modal-body text-center">
                    Are you sure you want to <strong>delete</strong> the book <strong>"<%= bookdetails.getBookName() %>"</strong> completely?
                  </div>
                  <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                    <button type="submit" class="btn btn-danger">Remove All</button>
                  </div>
                </div>
            </form>
          </div>
        </div>
        <% } %>
    </div>
</div>

<!-- Message Modal -->
<% if ((successMsg != null && !successMsg.trim().isEmpty()) || (errorMsg != null && !errorMsg.trim().isEmpty())) { %>
<div class="modal fade" id="msgModal" tabindex="-1" aria-labelledby="msgModalLabel" aria-hidden="true">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content border-<%= successMsg != null ? "success" : "danger" %>">
            <div class="modal-header bg-<%= successMsg != null ? "success" : "danger" %> text-white">
                <h5 class="modal-title" id="msgModalLabel">📢 Status</h5>
                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal"></button>
            </div>
            <div class="modal-body text-center">
                <%= successMsg != null ? successMsg : errorMsg %>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-<%= successMsg != null ? "success" : "danger" %>" data-bs-dismiss="modal">OK</button>
            </div>
        </div>
    </div>
</div>
<script>
    window.addEventListener('DOMContentLoaded', () => {
        new bootstrap.Modal(document.getElementById('msgModal')).show();
    });
</script>
<% } %>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
