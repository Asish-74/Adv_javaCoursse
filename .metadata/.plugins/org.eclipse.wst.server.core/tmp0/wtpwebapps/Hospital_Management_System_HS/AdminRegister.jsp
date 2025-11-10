<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>MediCare+ Register</title>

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
html, body {
	height: 100%;
	margin: 0;
}

body {
	font-family: 'Poppins', sans-serif;
	background: url('Medi_Background2.png') no-repeat center center/cover;
	background-attachment: fixed;
	color: #fff;
}

body::before {
	content: "";
	position: absolute;
	top: 0;
	left: 0;
	width: 100%;
	height: 100%;
	background: rgba(0, 0, 0, 0.55);
	z-index: 0;
	pointer-events: none;
}

/* Navbar */
.navbar {
	background: #22af77;
	box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
	z-index: 3;
}

.navbar-brand {
	font-weight: 700;
	font-size: 1.4rem;
	cursor: pointer;
}

/* Register Card Container */
.register-container {
	position: relative;
	z-index: 2;
	display: flex;
	align-items: center;
	justify-content: center;
	padding: 40px 15px 20px;
	min-height: auto;
}

/* Register Card */
.register-card {
	background: rgba(255, 255, 255, 0.95);
	backdrop-filter: blur(8px);
	border-radius: 16px;
	box-shadow: 0 8px 20px rgba(0, 0, 0, 0.18);
	padding: 20px;
	color: #222;
	max-width: 450px;
	width: 100%;
}

.register-card h3 {
	font-weight: 700;
	color: #22af77;
	margin-top: 8px;
}

input::placeholder {
	font-size: 0.9rem; /* adjust as needed */
	color: #555; /* optional: slightly darker placeholder */
}

.btn-register {
	background-color: #22af77;
	border: none;
	transition: 0.2s;
}

.btn-register:hover {
	background-color: #1d9666;
}

footer {
	background-color: #22af77;
	color: black;
	text-align: center;
	padding: 12px 0;
	position: relative;
	z-index: 2;
	margin-top: 24px;
}

@media ( max-width : 768px) {
	.register-card {
		padding: 20px;
		border-radius: 12px;
	}
	.register-card h3 {
		font-size: 1.3rem;
	}
	.btn-register {
		font-size: 1rem;
		padding: 10px;
	}
}

@media ( max-width : 480px) {
	.navbar-brand {
		font-size: 1.2rem;
	}
	.register-card {
		padding: 16px;
	}
	.register-container {
		padding: 30px 10px 15px;
	}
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
		</div>
	</nav>

	<!-- Register Section -->
	<div class="container register-container">
		<div class="register-card mt-5">
			<div class="text-center mb-3">
				<i class="bi bi-person-plus-fill fs-1 text-success"></i>
				<h3>Create an Account</h3>
				<p class="text-muted">Register to access MediCare+</p>
			</div>

			<form action="adminRegister" method="post">
				<div class="mb-3">
					<input type="text" name="name" class="form-control form-control-lg"
						placeholder="Full Name" required>
				</div>

				<div class="mb-3">
					<input type="email" name="email"
						class="form-control form-control-lg" placeholder="Email" required>
				</div>

				<div class="mb-3">
					<input type="password" name="password"
						class="form-control form-control-lg" placeholder="Password"
						required>
				</div>

				<div class="mb-3">
					<input type="password" name="confirmPassword"
						class="form-control form-control-lg"
						placeholder="Confirm Password" required>
				</div>

				<div class="d-grid mb-2">
					<button type="submit" class="btn btn-register btn-lg text-white">
						<i class="bi bi-person-check-fill"></i> Register
					</button>
				</div>
			</form>

			<div class="text-center mt-2">
				Already have an account? <a href="AdminLogin.jsp"
					class="text-decoration-none text-primary fw-semibold">Login
					here</a>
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
