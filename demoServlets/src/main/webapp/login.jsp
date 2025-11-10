<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>

<html>
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr"
      crossorigin="anonymous"
    />
    <title>Document</title>

    <style>
      html, body {
  height: 100%;   /* Make both take full viewport height */
  margin: 0;
}

body {
  background: linear-gradient(
    45deg,
    rgb(0, 0, 0) 33%,
    rgb(161, 0, 0) 33% 66%,
    black 66%
  );
  background-repeat: no-repeat;
  background-size: cover; /* Ensures it covers the full page */
}
.bg-danger{
background-color:"red"
}

    </style>
  </head>
<body>
<div class="m-auto w-50 mt-5">
      <h1 class="text-white">Login</h1>
      <form class="form border" action="login" method="get">
        <div class="form-label-input mt-2">
          <label class="ms-5 text-white">Username:</label>
          <input type="text" placeholder="Enter the username" name ="username" class="form-control ms-5 w-75" />
        </div>
        <div class="form-label-input mt-2">
          <input type="password" placeholder="Enter the Password" name="password" class="form-control ms-5 w-75" />

        </div>
        
        <div class="text-center  w-25 mb-3">
            <button type="submit" value="LOGIN" class="btn bg-danger text-white m-auto mt-3">Login</button>
        </div>
      </form>
      </div>
</body>
</html>
