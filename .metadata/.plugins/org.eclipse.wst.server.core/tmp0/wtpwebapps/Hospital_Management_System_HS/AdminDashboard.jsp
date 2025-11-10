<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    // Session validation
    String email=(String)session.getAttribute("email");
	String name =(String)session.getAttribute("name");
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>MediCare+ Admin Dashboard</title>

<!-- Bootstrap -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">

<style>
body {
    font-family: 'Poppins', sans-serif;
    background: #f8f9fa;
}
.navbar {
    background-color: #22af77;
}
.navbar-brand {
    font-weight: 700;
}
.profile-icon {
    width: 40px;
    height: 40px;
    border-radius: 50%;
    background-color: white;
    color: #22af77;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 1.2rem;
}
.dropdown-toggle::after {
    display: none;
}
.feature-card {
    border: none;
    border-radius: 16px;
    box-shadow: 0 4px 10px rgba(0,0,0,0.1);
    transition: 0.3s;
}
.feature-card:hover {
    transform: translateY(-5px);
}
footer {
    background-color: #22af77;
    color: white;
    text-align: center;
    padding: 10px 0;
}
</style>
</head>

<body>

<!-- ✅ Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark">
  <div class="container-fluid px-4">
    <a class="navbar-brand" href="#"><i class="bi bi-hospital me-2"></i>MediCare+ Admin</a>

    <div class="dropdown ms-auto">
      <a href="#" class="d-flex align-items-center text-white text-decoration-none dropdown-toggle" id="dropdownUser"
         data-bs-toggle="dropdown" aria-expanded="false">
        <div class="profile-icon me-2"><i class="bi bi-person"></i></div>
        <strong><%= email %></strong>
      </a>
      <ul class="dropdown-menu dropdown-menu-end shadow">
        <li><h6 class="dropdown-header text-center"><%= email %></h6></li>
        <li><a class="dropdown-item" href="AdminProfile.jsp"><i class="bi bi-person-circle me-2"></i>Profile</a></li>
        <li><hr class="dropdown-divider"></li>
        <li><a class="dropdown-item text-danger" href="logout"><i class="bi bi-box-arrow-right me-2"></i>Logout</a></li>
      </ul>
    </div>
  </div>
</nav>

<!-- ✅ Dashboard Features -->
<div class="container features mt-5">
  <div class="row g-4 justify-content-center">

    <!-- Doctor -->
    <div class="col-md-4">
      <div class="card feature-card text-center p-4">
        <i class="bi bi-person-badge text-primary fs-1"></i>
        <h5 class="fw-bold mt-3">Doctor Management</h5>
        <p class="text-muted">Add departments, register doctors, and view them by specialization.</p>
        <a href="doctor/listDoctors.jsp" class="btn btn-primary rounded-pill px-4">Manage Doctors</a>
      </div>
    </div>

    <!-- Patient -->
    <div class="col-md-4">
      <div class="card feature-card text-center p-4">
        <i class="bi bi-people text-success fs-1"></i>
        <h5 class="fw-bold mt-3">Patient Management</h5>
        <p class="text-muted">Register new patients, update details, and maintain medical records.</p>
        <a href="patient/listPatients.jsp" class="btn btn-success rounded-pill px-4">Manage Patients</a>
      </div>
    </div>

    <!-- Appointment -->
    <div class="col-md-4">
      <div class="card feature-card text-center p-4">
        <i class="bi bi-calendar2-check text-danger fs-1"></i>
        <h5 class="fw-bold mt-3">Appointments</h5>
        <p class="text-muted">Schedule appointments between doctors and patients easily.</p>
        <a href="appointment/listAppointments.jsp" class="btn btn-danger rounded-pill px-4">View Appointments</a>
      </div>
    </div>

  </div>
</div>

<!-- ✅ Footer -->
<footer class="mt-5">
  <p>© 2025 MediCare+ | Designed by <strong>Asish</strong></p>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
