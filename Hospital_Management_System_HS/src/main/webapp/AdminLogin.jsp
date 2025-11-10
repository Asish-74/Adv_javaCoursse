<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>MediCare+ Login</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">

    <style>
        html, body {
            height: 100%;
        }
        body {
            font-family: 'Poppins', sans-serif;
            background: url('Medi_Background2.png') no-repeat center center/cover;
            background-attachment: fixed;
            position: relative;
            min-height: 100vh;
            margin: 0;
            color: #fff;
        }

        /* Dark overlay (clickable behind) */
        body::before {
            content: "";
            position: absolute;
            top: 0; left: 0;
            width: 100%; height: 100%;
            background: rgba(0, 0, 0, 0.55);
            z-index: 0;
            pointer-events: none;
        }

        /* Navbar */
        .navbar {
            background: #22af77;
            box-shadow: 0 2px 8px rgba(0,0,0,0.15);
            z-index: 3;
        }
        .navbar-brand {
            font-weight: 700;
            font-size: 1.4rem;
            cursor: pointer;
        }

        /* Login section */
        .login-container {
            position: relative;
            z-index: 2;
            min-height: calc(100vh - 72px);
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 100px 15px 40px; /* extra padding for mobile nav space */
        }

        /* Card styling */
        .login-card {
            background: rgba(255, 255, 255, 0.95);
            backdrop-filter: blur(8px);
            border-radius: 16px;
            box-shadow: 0 8px 20px rgba(0,0,0,0.18);
            padding: 36px;
            color: #222;
            max-width: 450px;
            width: 100%;
        }
        .login-card h3 {
            font-weight: 700;
            color: #22af77;
        }

        /* Button */
        .btn-login {
            background-color: #22af77;
            border: none;
            transition: 0.2s;
        }
        .btn-login:hover { background-color: #1d9666; }

        /* Footer */
        footer {
            background-color: #22af77;
            color: black;
            text-align: center;
            padding: 12px 0;
            position: relative;
            z-index: 2;
            margin-top: 24px;
        }

        /* Responsive */
        @media (max-width: 768px) {
            .login-card {
                padding: 28px;
                border-radius: 12px;
            }
            .login-card h3 {
                font-size: 1.3rem;
            }
            .btn-login {
                font-size: 1rem;
                padding: 10px;
            }
        }

        @media (max-width: 480px) {
            .navbar-brand {
                font-size: 1.2rem;
            }
            .login-card {
                padding: 24px;
            }
            .login-container {
                padding: 80px 10px 30px;
            }
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark fixed-top">
  <div class="container">
    <a class="navbar-brand" href="index.jsp">
      <i class="bi bi-hospital me-2"></i>MediCare+
    </a>
  </div>
</nav>

<!-- Login Section -->
<div class="container login-container">
    <div class="login-card">
        <div class="text-center mb-3">
            <i class="bi bi-person-circle fs-1 text-success"></i>
            <h3 class="mt-2">Admin Login</h3>
            <p class="text-muted">Access your dashboard</p>
        </div>

        <form action="AdminLogin" method="post">
            <div class="mb-3">
                <label class="form-label fw-semibold">Email</label>
                <input type="email" name="email" class="form-control form-control-lg" placeholder="Enter Email" required>
            </div>

            <div class="mb-3">
                <label class="form-label fw-semibold">Password</label>
                <input type="password" name="password" class="form-control form-control-lg" placeholder="Enter password" required>
            </div>

            <div class="d-grid mb-2">
                <button type="submit" class="btn btn-login btn-lg text-white">
                    <i class="bi bi-box-arrow-in-right"></i> Login
                </button>
            </div>
        </form>

        <div class="text-center mt-2">
            New user?
            <a href="AdminRegister.jsp" class="text-decoration-none text-primary fw-semibold">Register here</a>
            ||
            <a href="forgotPassword.jsp" class="text-decoration-none text-success fw-semibold">Forgot Password?</a>
        </div>
    </div>
</div>

<!-- Footer -->
<footer>
    <p class="mb-0">© 2025 MediCare+ | Designed by <strong>Asish</strong></p>
</footer>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
