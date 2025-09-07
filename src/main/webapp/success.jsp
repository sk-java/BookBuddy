<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Success</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container text-center mt-5">
    <h2 class="text-success mb-4">
        <%= request.getAttribute("success") != null ? request.getAttribute("success") : "Operation successful!" %>
    </h2>
    <a href="index.jsp" class="btn btn-outline-primary">Back to Home</a>
</body>
</html>