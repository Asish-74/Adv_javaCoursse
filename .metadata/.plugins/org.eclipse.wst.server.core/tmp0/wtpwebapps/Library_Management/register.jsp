<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>Register - Library Management System</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
  <div class="row justify-content-center">
    <div class="col-md-6">
      <div class="card shadow-lg p-4">
        <h3 class="text-center text-primary mb-4"> Register</h3>
        <form action="Register" method="get">
        
         	<div class="mb-3">
            <label class="form-label">Id</label>
            <input type="text" class="form-control" name="id" placeholder="Enter your Id" required>
          </div> 
           
          <div class="mb-3">
            <label class="form-label">Full Name</label>
            <input type="text" class="form-control" name="name" placeholder="Enter your full name" required>
          </div>

          <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" class="form-control" name="email" placeholder="Enter your email" required>
          </div>

          <div class="mb-3">
            <label class="form-label">Password</label>
            <input type="password" class="form-control" name="password" placeholder="Enter a password" required>
          </div>

          <div class="mb-3">
            <label class="form-label">Role</label>
            <select name="role" class="form-control">
              <option value="student">Student</option>
              <option value="admin">Admin</option>
            </select>
          </div>

          <button type="submit" class="btn btn-primary w-100">Register</button>
        </form>

        <p class="text-center mt-3">Already have an account? 
          <a href="login.jsp" class="text-decoration-none">Login</a>
        </p>
      </div>
    </div>
  </div>
</div>

</body>
</html>
