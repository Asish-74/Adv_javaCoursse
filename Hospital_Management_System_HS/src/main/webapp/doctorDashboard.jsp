<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="javax.servlet.http.*, javax.servlet.*" %>
<%
   String name=(String)session.getAttribute("doctorName");
   String email=(String)session.getAttribute("email");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Doctor Dashboard - MediCare+</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background-color: #f4f9f6;
        }
        .navbar {
            background-color: #22af77;
        }
        .card {
            border: none;
            border-radius: 12px;
            box-shadow: 0 3px 10px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark">
  <div class="container">
    <a class="navbar-brand fw-bold" href="#">MediCare+ | Doctor Portal</a>
    <div class="ms-auto">
      <a href="DoctorLogout" class="btn btn-light btn-sm">Logout</a>
    </div>
  </div>
</nav>

<!-- Dashboard Content -->
<div class="container mt-5">
    <div class="card p-4 text-center">
        <h3>Welcome, Dr. <%= name %> 👨‍⚕️</h3>
        <p class="text-muted">Email: <%= email %></p>

        <hr>
        <div class="row mt-4">
            <div class="col-md-4 mb-3">
                <a href="#" class="btn btn-success w-100">View Appointments</a>
            </div>
            <div class="col-md-4 mb-3">
                <a href="#" class="btn btn-primary w-100">Patient Records</a>
            </div>
            <div class="col-md-4 mb-3">
                <a href="#" class="btn btn-warning w-100">Update Profile</a>
            </div>
        </div>
    </div>
</div>

</body>
</html>
