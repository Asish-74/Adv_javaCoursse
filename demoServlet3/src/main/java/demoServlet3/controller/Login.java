package demoServlet3.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import demoServlet3.entity.User;
import demoServlet3.service.userServicess;

@WebServlet("/login")
public class Login extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String emailid=req.getParameter("emailid");
	String password=req.getParameter("password");
	
	User user=new User();
	user.setEmailid(emailid);
	user.setPassword(password);
	userServicess service=new userServicess();
	List<User>l=service.fetchByPassword(emailid,password);
	
	if(!l.isEmpty()) {
		HttpSession session= req.getSession();
		session.setAttribute("email", emailid);
		System.out.println("Session created");
		
		String em=(String)session.getAttribute("email");
		System.out.println(em);
		
		 RequestDispatcher dispatcher=  req.getRequestDispatcher("home.jsp");
		 dispatcher.forward(req, resp);
	 }
	 else {
//		 RequestDispatcher dispatcher = req.getRequestDispatcher("");
//   	    dispatcher.include(req, resp);
			PrintWriter pr= resp.getWriter();
			pr.println("<h1 style='color:red;text-align:center;'>Login Failed</h1>");
		 RequestDispatcher dispatcher1 = req.getRequestDispatcher("login.jsp");
   	 dispatcher1.include(req, resp);
	 }
}
}
