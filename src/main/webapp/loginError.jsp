<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login Error</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container text-center mt-5">
        <div class="alert alert-danger" role="alert">
            <h4 class="alert-heading">Login Failed!</h4>
            <p>Oops! There was an error with your login credentials. Please try again.</p>
            <hr>
            <p class="mb-0">If the issue persists, contact support.</p>
        </div>
        <a href="admin_login.jsp" class="btn btn-primary mt-3">Retry Login</a>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>