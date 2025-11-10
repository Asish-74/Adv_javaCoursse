<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Registration | Techno School</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <!-- Header -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm">
        <div class="container">
            <a class="navbar-brand fw-bold" href="#">Techno School</a>
        </div>
    </nav>

    <!-- Registration Section -->
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">

                <!-- Registration Card -->
                <div class="card shadow-lg border-0 rounded-4">
                    <div class="card-body p-5">
                        <h2 class="text-center text-primary mb-4 fw-bold">Student Registration</h2>

                        <!-- Registration Form -->
                        <form action="registers" method="post">

                            <!-- ID -->
                            <div class="mb-3">
                                <label for="id" class="form-label fw-semibold">Student ID</label>
                                <input type="number" class="form-control" id="id" name="id" placeholder="Enter student ID" required>
                            </div>

                            <!-- Name -->
                            <div class="mb-3">
                                <label for="name" class="form-label fw-semibold">Full Name</label>
                                <input type="text" class="form-control" id="name" name="name" placeholder="Enter student name" required>
                            </div>

                            <!-- Age -->
                            <div class="mb-4">
                                <label for="age" class="form-label fw-semibold">Age</label>
                                <input type="number" class="form-control" id="age" name="age" placeholder="Enter student age" required>
                            </div>

                            <!-- Submit Button -->
                            <div class="d-grid">
                                <button type="submit" class="btn btn-success btn-lg shadow-sm">Register</button>
                            </div>

                            <!-- Login Redirect -->
                            <div class="text-center mt-3">
                                <p class="mb-0">Already registered? 
                                    <a href="login.jsp" class="text-decoration-none fw-bold text-primary">Login</a>
                                </p>
                            </div>
                        </form>
                    </div>
                </div>
                <!-- End Card -->

            </div>
        </div>
    </div>

    <!-- Footer -->
    <footer class="bg-primary text-white text-center py-3 mt-5 shadow-sm">
        <p class="mb-0">&copy; 2025 Techno School. All Rights Reserved.</p>
    </footer>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
