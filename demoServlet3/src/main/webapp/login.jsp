<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<html>
    <head>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <style>
        body{
            background: linear-gradient(175deg, #2e478f, red)
        }
    </style>
<body>
<form class="form-control w-25 m-auto mt-5 text-center p-3 border-dark" action="login" method="get">
<h1 class="text-secondary">Login</h1>

<div>
<!-- <label>Email id</label> -->
<input class="form-control w-100 mt-2  ps-3" type="text" name="emailid" placeholder="Email" required>
</div>

<div>
<!-- <label>Password</label> -->
<input class="form-control w-100 mt-2 ps-3" type="text" name="password" placeholder="password" required>
</div>

<button class="w-100 btn bg-primary mt-3 p-2">Login</button>
<div class="login d-flex justify-content-center m-auto ">
        <a class="nav-link text-primary" href=""> forgot Password</a>
        <p class="mx-2"> || </p>
        <a class="nav-link text-primary" href="index.jsp">Register</a>
      </div>
</form> 
</body>
</html>
