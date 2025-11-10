<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Login - MyBank</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">
  <style>
    body {
      background: linear-gradient(135deg, #024387, #9c0101);
      height: 100vh;
      font-family: 'Segoe UI', sans-serif;
    }
    .card {
      margin: auto;
      margin-top:10%;
      padding: 30px;
      border-radius: 15px;
      max-width: 400px;
      width: 100%;
      background: #fff;
      box-shadow: 0 8px 20px rgba(0,0,0,0.15);
      text-align: center;
    }
    .card h2 { color: #007bff; margin-bottom: 20px; }
    .form-control { border-radius: 8px; margin-bottom: 12px; }
    .btn-primary { background-color: #007bff; border: none; border-radius: 8px; width: 100%; }
    .btn-primary:hover { background-color: #0056b3; }
    .text-link a { text-decoration: none; color: #007bff; }
    .text-link a:hover { text-decoration: underline; }
  </style>
</head>
<body>

  <div class="card">
    <h2>Login</h2>
   
    <form action="login" method="get">
      <input type="email" class="form-control" name="email" placeholder="Email" required>
      <input type="password" class="form-control" name="password" placeholder="Password" required>
      <button type="submit" class="btn btn-primary">Login</button>
    </form>
    
    <div class="text-link mt-2">
      Don't have an account? <a href="index.jsp">Register</a>
    </div>
  </div>

  <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
