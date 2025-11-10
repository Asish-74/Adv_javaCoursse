<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Doctor Registration - MediCare+</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css" rel="stylesheet">
    <!-- Google Fonts -->
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">

    <style>
        html, body { height: 100%; }
        body {
            font-family: 'Poppins', sans-serif;
            background: url('Medi_Background2.png') no-repeat center center/cover;
            background-attachment: fixed;
            margin: 0;
            color: #fff;
        }
        body::before {
            content: "";
            position: absolute;
            top: 0; left: 0;
            width: 100%; height: 100%;
            background: rgba(0, 0, 0, 0.55);
            z-index: 0;
        }

        /* Navbar */
        .navbar { background: #22af77; box-shadow: 0 2px 8px rgba(0,0,0,0.15); z-index: 3; }
        .navbar-brand { font-weight: 700; font-size: 1.4rem; cursor: pointer; }

        /* Registration Card */
        .register-container {
            position: relative;
            z-index: 2;
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            padding: 40px 15px;
        }
        .register-card {
            background: rgba(255, 255, 255, 0.95);
            backdrop-filter: blur(8px);
            border-radius: 16px;
            box-shadow: 0 6px 20px rgba(0,0,0,0.18);
            padding: 24px;
            color: #222;
            max-width: 800px;
            width: 100%;
        }
        .register-card h3 { font-weight: 700; color: #22af77; margin-bottom: 8px; }
        .register-card p { margin-bottom: 16px; }
        .btn-register { background-color: #22af77; border: none; transition: 0.2s; }
        .btn-register:hover { background-color: #1d9666; }

        /* Footer */
        footer { background-color: #22af77; color: black; text-align: center; padding: 12px 0; margin-top: 24px; }

        /* Responsive */
        @media (max-width: 768px) {
            .register-card { padding: 20px; }
            .register-card h3 { font-size: 1.3rem; }
            .btn-register { font-size: 1rem; padding: 10px; }
        }
        @media (max-width: 480px) {
            .navbar-brand { font-size: 1.2rem; }
            .register-card { padding: 16px; }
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

<!-- Registration Section -->
<div class="container register-container">
    <div class="register-card">
        <div class="text-center mb-3">
            <i class="bi bi-person-badge fs-1 text-success"></i>
            <h3>Doctor Registration</h3>
            <p>Create your account to access your dashboard</p>
        </div>

        <form action="doctorRegister" method="post">
            <div class="row g-3">
                <!-- Name -->
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Full Name</label>
                    <input type="text" name="name" class="form-control form-control-lg" placeholder="Enter your name" required>
                </div>

                <!-- Email -->
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Email</label>
                    <input type="email" name="email" class="form-control form-control-lg" placeholder="Enter email" required>
                </div>

                <!-- Password -->
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Password</label>
                    <input type="password" name="password" class="form-control form-control-lg" placeholder="Enter password" required>
                </div>

                <!-- Confirm Password -->
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Confirm Password</label>
                    <input type="password" name="cpassword" class="form-control form-control-lg" placeholder="Confirm password" required>
                </div>

                <!-- Specialization (full width) -->
                <div class="col-md-6">
                    <label class="form-label fw-semibold">Admin Email</label>
                    <input type="email" name="adminEmail" class="form-control form-control-lg" placeholder="Enter email" required>
                </div>
                <div class="col-6">
                    <label class="form-label fw-semibold">Specialization</label>
                    <input type="text" name="specialization" class="form-control form-control-lg" placeholder="Enter your specialization" required>
                </div>
            </div>

            <div class="d-grid mt-3">
                <button type="submit" class="btn btn-register btn-lg text-white">
                    <i class="bi bi-person-plus"></i> Register
                </button>
            </div>
        </form>

        <div class="text-center mt-2">
            Already registered? 
            <a href="login.html" class="text-decoration-none text-primary fw-semibold">Login here</a>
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
