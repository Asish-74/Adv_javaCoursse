<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Employee Management System</title>
  <!-- Bootstrap CSS -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <!-- Icons -->
  <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css" rel="stylesheet">
  <style>
    body {
      background: #f8f9fa;
    }
    .navbar {
      background: linear-gradient(90deg, #007bff, #0056b3);
    }
    .navbar-brand, .nav-link {
      color: #fff !important;
    }
    .hero-section {
      text-align: center;
      padding: 60px 20px;
      background: linear-gradient(to right, #007bff, #00c6ff);
      color: white;
      border-radius: 12px;
      margin-bottom: 30px;
    }
    .card {
      border-radius: 15px;
      transition: transform 0.3s, box-shadow 0.3s;
    }
    .card:hover {
      transform: translateY(-5px);
      box-shadow: 0px 6px 20px rgba(0,0,0,0.2);
    }
  </style>
</head>
<body>

  <nav class="navbar navbar-expand-lg">
    <div class="container">
      <a class="navbar-brand fw-bold" href="#">EmployeeMS</a>
      <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
        <span class="navbar-toggler-icon"></span>
      </button>
      <div class="collapse navbar-collapse" id="navbarNav">
        <ul class="navbar-nav ms-auto">
          <li class="nav-item"><a class="nav-link" href="#">Dashboard</a></li>
          <li class="nav-item"><a class="nav-link" href="#">Employees</a></li>
          <li class="nav-item"><a class="nav-link" href="#">Departments</a></li>
          <li class="nav-item"><a class="nav-link" href="#">Attendance</a></li>
          <!--  <li class="nav-item"><a class="nav-link" href="#">Logout</a></li>-->
        </ul>
      </div>
    </div>
  </nav>

  <!-- Hero Section -->
  <section class="hero-section container mt-4">
    <h1 class="fw-bold">Welcome to Employee Management System</h1>
    <p class="lead">Manage employees, departments, and attendance in one place.</p>
    <a href="optional.jsp" class="btn btn-light btn-lg mt-3">Get Started</a>
  </section>

  <!-- Features Section -->
  <div class="container">
    <div class="row g-4">
      <div class="col-md-4">
        <div class="card text-center p-3 shadow-sm">
          <i class="bi bi-people-fill display-4 text-primary"></i>
          <div class="card-body">
            <h5 class="card-title">Manage Employees</h5>
            <p class="card-text">Add, update, and view employee records easily.</p>
            <a href="#" class="btn btn-primary">Go</a>
          </div>
        </div>
      </div>
      <div class="col-md-4">
        <div class="card text-center p-3 shadow-sm">
          <i class="bi bi-building display-4 text-success"></i>
          <div class="card-body">
            <h5 class="card-title">Departments</h5>
            <p class="card-text">Organize employees into different departments.</p>
            <a href="#" class="btn btn-success">Go</a>
          </div>
        </div>
      </div>
      <div class="col-md-4">
        <div class="card text-center p-3 shadow-sm">
          <i class="bi bi-calendar-check display-4 text-danger"></i>
          <div class="card-body">
            <h5 class="card-title">Attendance</h5>
            <p class="card-text">Track employee attendance and work records.</p>
            <a href="#" class="btn btn-danger">Go</a>
          </div>
        </div>
      </div>
    </div>
  </div>

  <!-- Footer -->
  <footer class="text-center mt-5 p-3 bg-light">
    <p class="mb-0">© 2025 Employee Management System | Designed by Asish</p>
  </footer>

  <!-- Bootstrap JS -->
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
