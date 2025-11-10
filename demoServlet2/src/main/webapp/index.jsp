<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Registration</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body {
      background:linear-gradient(135deg, #024387, #9c0101);
      height: 100vh;  
      font-family: 'Segoe UI', sans-serif;
    }
    .card {
      border-radius: 15px;
      padding: 30px 25px;
      width: 100%;
      max-width: 400px;
      box-shadow: 0 8px 20px rgba(0,0,0,0.15);
      background-color: #fff;
      margin:auto;
      margin-top: 5%;
    }
    .card h2 {
      text-align: center;
      margin-bottom: 20px;
      font-weight: bold;
      color: #007bff;
    }
    .form-control, .form-select {
      padding: 8px 12px;
      font-size: 0.95rem;
      border-radius: 8px;
    }
    .btn-primary {
      background-color: #007bff;
      border: none;
      border-radius: 8px;
      font-weight: bold;
      transition: 0.3s;
    }
    .btn-primary:hover {
      background-color: #0056b3;
    }
    .mb-3 {
      margin-bottom: 12px !important;
    }
    .login-link {
      text-align: center;
      margin-top: 10px;
      font-size: 0.9rem;
    }
    .login-link a {
      color: #007bff;
      text-decoration: none;
    }
    .login-link a:hover {
      text-decoration: underline;
    }
  </style>
</head>
<body>

  <div class="card">
    <h2>New USer</h2>
    <form action="Register" method="get">
      <div class="mb-3">
        <input type="text" class="form-control" name="name" placeholder="Full Name" required>
      </div>
      <div class="mb-3 d-flex gap-2">
        <input type="number" class="form-control" name="age" placeholder="Age" required>
        <select class="form-select" name="gender" required>
          <option value="">Gender</option>
          <option value="Male">Male</option>
          <option value="Female">Female</option>
        </select>
      </div>
      <div class="mb-3">
        <input type="text" class="form-control" name="mobile" placeholder="Mobile Number" required>
      </div>
      <div class="mb-3">
        <input type="email" class="form-control" name="email" placeholder="Email" required>
      </div>
      <div class="mb-3 d-flex gap-2">
        <input type="password" class="form-control" name="password" placeholder="Password" required>
        <input type="password" class="form-control" name="confirmPassword" placeholder="Confirm Password" required>
      </div>
      <div class="mb-3">
        <input type="text" class="form-control" name="branch_name" placeholder="Branch Name" required>
      </div>
      <div class="d-grid">
        <button type="submit" class="btn btn-primary">Register</button>
      </div>
      <!-- Login Link -->
      <div class="login">
        Already have an account? <a href="login.jsp">Login</a>
      </div>
    </form>
  </div>
<!-- Footer -->
<footer class="bg-dark text-white text-center py-3 mt-5">
  <div>
    <p class="mb-1"><strong>MyBank</strong> - Secure Banking for Everyone</p>
    <p class="mb-0">
      <a href="index.jsp" class="text-white text-decoration-none mx-2">Home</a> |
      <a href="Register" class="text-white text-decoration-none mx-2">Register</a> |
      <a href="Login.html" class="text-white text-decoration-none mx-2">Login</a> |
      <a href="#" class="text-white text-decoration-none mx-2">About Us</a>
    </p>
    <small>© 2025 MyBank. All Rights Reserved.</small>
  </div>
</footer>

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
