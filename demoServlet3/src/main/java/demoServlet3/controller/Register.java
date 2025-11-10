package demoServlet3.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import demoServlet3.entity.User;
import demoServlet3.service.userServicess;

@WebServlet("/register")
public class Register extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	int userid=(int)(Math.random()*100);
	String username=req.getParameter("username");
	int age=Integer.parseInt(req.getParameter("age"));
	String email=req.getParameter("emailid");
	String password=req.getParameter("password");
	String address=req.getParameter("address");
	
	User user= new User();
	user.setId(userid);
	user.setUsername(username);
	user.setAge(age);
	user.setEmailid(email);
	user.setPassword(password);
	user.setAddress(address);
	userServicess service=new userServicess();
	int res=service.save(user);
	if(res>0) {
		RequestDispatcher dispatcher=req.getRequestDispatcher("login.jsp");
		dispatcher.forward(req, resp);
	}
	else {
		PrintWriter pr= resp.getWriter();
		pr.println("<h1 style='color:red;text-align:center;'>Registration Failed</h1>");
		RequestDispatcher dispatcher=req.getRequestDispatcher("index.jsp");
		dispatcher.include(req, resp);
	}
	
}
}
