<html>
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-LN+7fdVzj6u52u30Kp6M/trliBMCMKTyK833zpbD+pXdCLuTusPj697FH4R/5mcr"
	crossorigin="anonymous" />
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">
<title>Document</title>

<style>
html, body {
	margin: 0; /* remove default body margin */
}

body {
	background: linear-gradient(45deg, rgb(0, 0, 0) 33%, rgb(161, 0, 0) 33%
		66%, black 66%);
	background-repeat: no-repeat;
	background-size: cover;
}
</style>
</head>
<body>
	<div class="m-auto w-50 mt-5">
		<h1 class="text-white">Wellcome To Servlet</h1>
		<form class="form border" action="register" method="get">
			<div class="form-label-input mt-2">
				<label class="ms-5 text-white">ID:</label> <input type="text"
					placeholder="Enter the ID" name="id" class="form-control ms-5 w-75"
					required />
			</div>
			<div class="form-label-input mt-2">
				<label class="ms-5 text-white">Name:</label> <input type="text"
					placeholder="Enter the Name" name="name"
					class="form-control ms-5 w-75" required />
			</div>
			<div class="form-label-input mb-3">
				<label class="ms-5 text-white">Age:</label> <input type="number"
					placeholder="Enter the Age" name="age"
					class="form-control  ms-5 w-75" required />
			</div>
			<div class="form-label-input mt-2">
				<label class="ms-5 text-white">Password:</label> <input type="text"
					placeholder="Enter the Password" name="password"
					class="form-control ms-5 w-75" required />
			</div>
			<div class="form-label-input mt-2">
				<label class="ms-5 text-white">Confrim Password:</label> <input
					type="text" placeholder="Enter the confrim Password"
					name="confrimpassword" class="form-control ms-5 w-75" required />
			</div>
			<div class="text-center  w-75 mb-3">
				<button type="submit" value="REGISTER"
					class="btn bg-warning mt-3 m-auto ">Register</button>
			</div>
		</form>
	</div>
</body>
</html>
