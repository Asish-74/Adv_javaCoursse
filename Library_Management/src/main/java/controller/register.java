package controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Entity.User;
import Services.UserServices;

@WebServlet("/Register")
public class register extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		 String name = req.getParameter("name");
		 String email = req.getParameter("email");
		 String password = req.getParameter("password");
		 String role = req.getParameter("role");
		 
		 User user= new User();
		 user.setId(id);
		 user.setName(name);
		 user.setEmail(email);
		 user.setPassword(password);
		 user.setRole(role);
		 
		 UserServices usc= new UserServices();
		 int result=usc.save(user);
		 
		 if (result > 0) {
             
         	RequestDispatcher dispatcher =req.getRequestDispatcher("login.jsp");
         	dispatcher.forward(req, resp);
         }
		 else{
			 PrintWriter pr1 = resp.getWriter();
             pr1.println("<h1 style='color:red;text-align:center;'>Registration Failed</h1>");
         	RequestDispatcher dispatcher1 =req.getRequestDispatcher("index.jsp");
         	dispatcher1.include(req, resp);
		 }
		 
		 
	}
}
