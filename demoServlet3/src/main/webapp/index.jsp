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
<form class="form-control w-25 m-auto mt-5 text-center p-3 border-dark" action="register" method="get">
<h1 class="text-secondary">Register Here</h1>
<div>
<!-- <label>Username</label> -->
<input class="form-control w-100 mt-2 ps-3" type="text" name="username" placeholder="Username" required>
</div>

<div>
<!-- <label>Age</label> -->
<input class="form-control w-100 mt-2  ps-3 " type="number" name="age" placeholder="Age" required>
</div> 
<div>
<!-- <label>Email id</label> -->
<input class="form-control w-100 mt-2  ps-3" type="text" name="emailid" placeholder="Email" required>
</div>

<div>
<!-- <label>Password</label> -->
<input class="form-control w-100 mt-2 ps-3" type="text" name="password" placeholder="password" required>
</div>
<div>
<!-- <label>Address</label> -->
<textarea class="form-control w-100 mt-2 ps-3" name="address" rows="4" cols="20" placeholder="AT/PO/DIST/STATE/PIN" required></textarea>
</div>
<button class="w-100 btn bg-primary mt-3 p-2">Register</button>
<div class="login d-flex justify-content-center m-auto ">
        Already have an account?  <a class="nav-link text-primary" href="login.jsp">  Login</a>
      </div>
</form>
</body>
</html>
