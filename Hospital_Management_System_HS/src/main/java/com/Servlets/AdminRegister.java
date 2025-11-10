package com.Servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.Entity.Admin;
import com.Services.AdminServices;

@WebServlet("/adminRegister")
public class AdminRegister extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String email= req.getParameter("email");
		String password=req.getParameter("password");
		String cpassword=req.getParameter("confirmPassword");
		if(!password.equals(cpassword)) {
			PrintWriter pr = resp.getWriter();
	        pr.println("<h1 style='color:red;text-align:center;'>Password not Matched</h1>");
	        RequestDispatcher dispatcher = req.getRequestDispatcher("register.jsp");
	        dispatcher.include(req, resp);
	        return;
		}
		Admin admin =new Admin();
		AdminServices services= new AdminServices();
		
		admin.setName(name);
		admin.setEmail(email);
		admin.setPassword(cpassword);
		try {
			services.save(admin);
		}catch(Exception e) {
			e.printStackTrace(); // just written for track the exception
		}
		System.out.println("data saved");
		RequestDispatcher dispatcher = req.getRequestDispatcher("AdminLogin.jsp");
		dispatcher.forward(req, resp);		
		
	}
}
