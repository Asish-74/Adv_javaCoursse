<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>MediCare+ Hospital System</title>

<!-- Bootstrap CSS -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<!-- Icons -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css"
	rel="stylesheet">
<!-- Google Fonts -->
<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap"
	rel="stylesheet">

<style>
body {
	font-family: 'Poppins', sans-serif;
	background-color: #f2f7ff;
}

/* Navbar */
.navbar {
	background: #22af77;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
}

.navbar-brand {
	font-weight: 700;
	font-size: 1.5rem;
}

/* Hero Section with Hospital Background */
.hero {
	background: url('Medi_Background2.png') no-repeat center center/cover;
	/* Add your hospital image path */
	color: white;
	padding: 100px 20px;
	text-align: center;
	position: relative;
}

/* Optional: Add a dark overlay for better text readability */
.hero::before {
	content: "";
	position: absolute;
	top: 0;
	left: 0;
	width: 100%;
	height: 100%;
	background: rgba(0, 0, 0, 0.5); /* adjust darkness */
	z-index: 1;
}

.hero .container {
	position: relative;
	z-index: 2; /* make text appear above overlay */
}

/* Cards Section */
.features {
	margin-top: -60px;
}

.feature-card {
	border: none;
	border-radius: 20px;
	background: rgba(255, 255, 255, 0.85);
	backdrop-filter: blur(10px);
	box-shadow: 0 8px 20px rgba(0, 0, 0, 0.1);
	transition: all 0.3s ease;
}

.feature-card:hover {
	transform: translateY(-8px);
	box-shadow: 0 12px 25px rgba(0, 0, 0, 0.15);
}

.feature-card i {
	font-size: 3rem;
	margin-bottom: 15px;
}

/* Footer */
footer {
	background-color: #22af77;
	color: black;
	text-align: center;
	padding: 20px 0;
	margin-top: 80px;
}
</style>
</head>
<body>

	<!-- Navbar -->
	<nav class="navbar navbar-expand-lg navbar-dark fixed-top">
		<div class="container">
			<a class="navbar-brand" href="index.jsp"> <i
				class="bi bi-hospital me-2"></i>MediCare+
			</a>
			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#navbarNav">
				<span class="navbar-toggler-icon"></span>
			</button>
			<div class="collapse navbar-collapse justify-content-end"
				id="navbarNav">
				<ul class="navbar-nav">
					<li class="nav-item"><a class="nav-link active"
						href="index.jsp">Home</a></li>
					<li class="nav-item"><a class="nav-link"
						href="doctor/listDoctors.jsp">Contact us</a></li>
					<li class="nav-item"><a class="nav-link"
						href="patient/listPatients.jsp">About</a></li>
					<li class="nav-item"><a class="nav-link" href="AdminLogin.jsp"><i
							class="bi bi-box-arrow-in-right"></i> Login</a></li>
				</ul>
			</div>
		</div>
	</nav>

	<!-- Hero Section -->
	<section
		class="hero d-flex flex-column justify-content-center align-items-center">
		<div class="container">
			<h1>
				Welcome to <span class="fw-bold">MediCare+</span>
			</h1>
			<p>Smart Hospital Management System for Admins, Doctors &
				Patients</p>
			<!-- Get Started button triggers modal -->
			<button type="button" class="btn btn-light btn-lg mt-3"
				data-bs-toggle="modal" data-bs-target="#roleModal">
				<i class="bi bi-box-arrow-in-right"></i> Get Started
			</button>

		</div>
	</section>

	<!-- Role Selection Modal -->
	<div class="modal fade" id="roleModal" tabindex="-1"
		aria-labelledby="roleModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-dialog-centered">
			<div class="modal-content p-4 text-center">
				<div class="modal-header border-0">
					<h5 class="modal-title w-100" id="roleModalLabel">Select Your
						Role</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body d-flex justify-content-around mt-3">

					<!-- Admin -->
					<a href="AdminLogin.jsp"
						class="btn btn-primary btn-lg rounded-pill"> <i
						class="bi bi-shield-lock-fill me-2"></i> Admin
					</a>

					<!-- Doctor -->
					<a href="doctorLogin.jsp"
						class="btn btn-success btn-lg rounded-pill"> <i
						class="bi bi-person-badge me-2"></i> Doctor
					</a>

					<!-- Patient -->
					<a href="patientLogin.jsp"
						class="btn btn-danger btn-lg rounded-pill"> <i
						class="bi bi-people me-2"></i> Patient
					</a>

				</div>
			</div>
		</div>
	</div>


	<!-- Features Section -->
	<div class="container features mt-5">
		<div class="row g-4 justify-content-center">

			<!-- Doctor -->
			<div class="col-md-4">
				<div class="card feature-card text-center p-4">
					<i class="bi bi-person-badge text-primary"></i>
					<h5 class="fw-bold mt-3">Doctor Management</h5>
					<p class="text-muted">Add departments, register doctors, and
						view them by specialization.</p>
					<a href="AdminLogin.jsp"
						class="btn btn-primary rounded-pill px-4">Manage Doctors</a>
				</div>
			</div>

			<!-- Patient -->
			<div class="col-md-4">
				<div class="card feature-card text-center p-4">
					<i class="bi bi-people text-success"></i>
					<h5 class="fw-bold mt-3">Patient Management</h5>
					<p class="text-muted">Register new patients, update details,
						and maintain medical records.</p>
					<a href="AdminLogin.jsp"
						class="btn btn-success rounded-pill px-4">Manage Patients</a>
				</div>
			</div>

			<!-- Appointment -->
			<div class="col-md-4">
				<div class="card feature-card text-center p-4">
					<i class="bi bi-calendar2-check text-danger"></i>
					<h5 class="fw-bold mt-3">Appointments</h5>
					<p class="text-muted">Schedule appointments between doctors and
						patients easily.</p>
					<a href="AdminLogin.jsp"
						class="btn btn-danger rounded-pill px-4">View Appointments</a>
				</div>
			</div>
		</div>
	</div>

	<!-- Footer -->
	<footer>
		<p class="mb-0">
			© 2025 MediCare+ | Designed by <strong>Asish</strong>
		</p>
	</footer>

	<!-- Bootstrap JS -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
