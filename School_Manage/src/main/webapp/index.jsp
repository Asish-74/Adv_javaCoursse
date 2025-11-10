<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Welcome | Techno School</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">

                <!-- Card -->
                <div class="card shadow-lg border-0 rounded-3">
                    <div class="card-body text-center p-5">

                        <h1 class="mb-4 text-primary fw-bold">Welcome to S.A.I.E.C School</h1>
                        <p class="text-muted mb-4">Choose an option below</p>

                        <!-- Register Button -->
                        <form action="register.jsp" method="get" class="d-grid gap-2 mb-3">
                            <button type="submit" class="btn btn-success btn-lg">
                            <!-- 📝 -->
                                 New Student Registration
                            </button>
                        </form>

                        <!-- Get All Students Button -->
                        <form action="display.jsp" method="get" class="d-grid gap-2">
                            <button type="submit" class="btn btn-info btn-lg text-white">
                                <!-- 📋 --> View All Students
                            </button>
                        </form>

                    </div>
                </div>

            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
