<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8" />
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.7/dist/css/bootstrap.min.css"
	rel="stylesheet" />
<title>Insert title here</title>
</head>
<style>
body {
	background: linear-gradient(175deg, #2e478f, red);
	height: 100vh;
}
</style>
<body>
<% String emailid= request.getParameter("emailid"); 
String password= request.getParameter("password"); 
// DB logic
if(emailid.equals(emailid) && password.equals(password)){
	HttpSession session1= request.getSession();
	session1.setAttribute("emailid", emailid);
	session1.setAttribute("password", password);
}

%>
<navbar class="navbar bg-primary text-white">
<h2 class="text-center"> wellcome <%=session.getAttribute("emailid")  %></h2>
<form action="logout" method="get">
		<button class="btn bg-warning me-3"> Logout</button>
		</form> 
</navbar>

	<div class="d-flex justify-content-between">
		<form class="form-control border-dark w-25 mt-5 ms-5" action="circle">
			<h3 class="text-center mt-2">Area of Circle</h3>
			<hr>
			<div>
				<h6>Radius</h6>
				<input type="number" placeholder="Enter the Radius" name="radius"
					class="form-control border-secondary" required />
			</div>
			<button class="btn btn-primary mt-3">Calculate</button>
		</form>
		<form class="form-control border-dark w-25 mt-5 me-5"
			action="triangle">
			<h3 class="text-center mt-2">Area of Triangle</h3>
			<hr>
			<div>
				<h6>Base</h6>
				<input type="number" placeholder="Enter the Base" name="base"
					class="form-control border-secondary mb-2" required />
			</div>
			<div>
				<h6>Height</h6>
				<input type="number" placeholder="Enter the Height" name="height"
					class="form-control border-secondary" required />
			</div>
			<button class="btn btn-primary mt-3">Calculate</button>
		</form>
		
			
	</div>
	
	<%@ page import="java.util.List" %>
	<%! public List<String> shoeList(){
		List<String> shoes= new ArrayList<String>();
		shoes.add("Puma");
		shoes.add("Nike");
		shoes.add("Adidas");
		shoes.add("RedTape");
		return shoes;
	} %>
	
	<%! int a=10 ;%>
	<%! public String hi(){
		return "hi()";
	} %>
	
	<h1 class="text-center mt-5">This is the value of a= <%= a %></h1>
	<h1 class="text-center mt-5">I am calling a method :  <%= hi() %></h1>
	
	<%@ include file= "header.jsp" %> <!--  include() using -->
	
	<h1 class="text-center">Shoes List= <%= shoeList() %></h1>
</body>
</html>
