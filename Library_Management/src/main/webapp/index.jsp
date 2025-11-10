<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>Library Management System</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
  <div class="container">
    <a class="navbar-brand fw-bold" href="#">Library System</a>
  </div>
</nav>

<!-- Hero Section -->
<div class="container text-center mt-5">
  <h1 class="display-4 text-primary">Welcome to Library Management System</h1>
  <p class="lead">Manage books, users, and borrowing in a simple way</p>
  
  <!-- Buttons -->
  <div class="mt-4">
    <a href="login.jsp" class="btn btn-success btn-lg m-2" method="get">Login</a>
    <a href="register.jsp" class="btn btn-warning btn-lg m-2">Register</a>
    <a href="viewBooks.jsp" class="btn btn-info btn-lg m-2">View Books</a>
  </div>
</div>

<!-- Footer -->
<footer class="bg-dark text-white text-center p-3 mt-5">
  <p class="mb-0">Made by <b>Asish Khuntia</b> | Library Management System</p>
</footer>

</body>
</html>
