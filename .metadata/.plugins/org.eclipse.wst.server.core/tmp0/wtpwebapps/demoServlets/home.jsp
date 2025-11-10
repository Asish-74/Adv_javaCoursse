<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Student Home Page</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">
  <script src="https://kit.fontawesome.com/a076d05399.js" crossorigin="anonymous"></script>
  <style>
    /* Only necessary custom styles */
    body {
      min-height: 100vh;
      background: linear-gradient(45deg, rgb(0, 0, 0) 33%, rgb(161, 0, 0) 33% 66%, black 66%);
      color: white;
    }

    .navbar {
      background-color: rgba(0,0,0,0.85);
    }

    .navbar-brand {
      color: #ffd700 !important;
    }

    .nav-link:hover {
      color: #ff4500 !important;
    }

    .footer {
      background-color: rgba(0,0,0,0.85);
    }

    .footer .social-icons a:hover {
      color: #ff4500;
      transform: scale(1.2);
      transition: transform 0.3s, color 0.3s;
    }
  </style>
</head>
<body>

<form action="home">
<nav class="navbar navbar-expand-lg navbar-dark shadow">
    <div class="container">
      <a class="navbar-brand fw-bold" href="#">StudentPortal</a>
      <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
        <span class="navbar-toggler-icon"></span>
      </button>
      <div class="collapse navbar-collapse justify-content-end" id="navbarNav">
        <ul class="navbar-nav">
          <li class="nav-item"><a class="nav-link active" href="#">Home</a></li>
          <li class="nav-item"><a class="nav-link" href="#">About</a></li>
          <li class="nav-item"><a class="nav-link" href="#">Profile</a></li>
        </ul>
      </div>
    </div>
  </nav>

  <!-- Content Section -->
  <div class="container text-center my-5">
    <h1 class="display-4">Welcome to Student Portal</h1>
    <p class="lead">Your one-stop hub for everything student-related.</p>
  <!--  <form action="home" method="get">
    <button type="submit" class="btn bg-warning">Show Data</button>
  </form>  -->
  
  <div class="d-flex justify-content-between mt-5">
   <form action="sortByid" method="get">
    <button type="submit" class="btn bg-warning">Sort By Id</button>
  </form>
  <form action="sortByName" method="get">
    <button type="submit" class="btn bg-warning">Sort By Name</button>
  </form>
  <form action="sortByAge" method="get">
    <button type="submit" class="btn bg-warning">Sort By Age</button>
  </form>
  </div> 
  </div>
  

  <!-- Footer -->
  <!-- <footer class="footer text-center py-4">
    <div class="container">
      <p class="mb-2">&copy; 2025 StudentPortal | All rights reserved</p>
      <div class="social-icons">
        <a href="#" class="text-white me-3"><i class="fab fa-facebook-f"></i></a>
        <a href="#" class="text-white me-3"><i class="fab fa-twitter"></i></a>
        <a href="#" class="text-white me-3"><i class="fab fa-instagram"></i></a>
      </div>
    </div>
  </footer> -->

</form>
  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
