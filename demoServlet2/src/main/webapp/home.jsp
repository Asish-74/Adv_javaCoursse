<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Bank Home</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
  <div class="container">
    <a class="navbar-brand" href="#">MyBank</a>
    <div>
      <a class="btn btn-light btn-sm" href="logout">Logout</a>
    </div>
  </div>
</nav>

<!-- Welcome -->
<div class="container text-center py-5">
  <h2 class="mb-3">Welcome to MyBank</h2>
  <p class="text-muted">Manage your account quickly and securely</p>
</div>

<!-- Quick Actions -->
<div class="container">
  <div class="row g-4">
    <div class="col-md-4">
      <div class="card shadow-sm h-100 text-center">
        <div class="card-body">
          <h5 class="card-title">Transaction History</h5>
          <p class="card-text">Add money to your account instantly.</p>
          <a href="#" class="btn btn-primary btn-sm">View</a>
        </div>
      </div>
    </div>
    <div class="col-md-4">
      <div class="card shadow-sm h-100 text-center">
        <div class="card-body">
          <h5 class="card-title">Transfer</h5>
          <p class="card-text">Securely Transfer your funds anytime.</p>
          <a href="#" class="btn btn-primary btn-sm">Withdraw</a>
        </div>
      </div>
    </div>
    <div class="col-md-4">
      <div class="card shadow-sm h-100 text-center">
        <div class="card-body">
          <h5 class="card-title">Balance</h5>
          <p class="card-text">Check your account balance easily.</p>
          <a href="#" class="btn btn-primary btn-sm">View Balance</a>
        </div>
      </div>
    </div>
  </div>
</div>

<!-- Footer -->
<footer class="bg-dark text-light text-center py-3 mt-5">
  <small>&copy; 2025 MyBank. All Rights Reserved.</small>
</footer>

</body>
</html>
