<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Error</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="container text-center mt-5">
    <h2 class="text-danger mb-4">
        <%= request.getAttribute("error") != null ? request.getAttribute("error") : "Something went wrong." %>
    </h2>
    <a href="index.jsp" class="btn btn-outline-secondary">Back to Home</a>
</body>
</html>