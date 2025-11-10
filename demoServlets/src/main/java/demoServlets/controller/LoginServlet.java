package demoServlets.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import demoServlets.entity.Students;
import demoServlets.services.StudentService;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp ) throws ServletException, IOException {
	String username=req.getParameter("username");
	String password=req.getParameter("password");
	System.out.println(username);
	System.out.println(password);
	
	 Students student = new Students();
     student.setName(username);
     student.setPassword(password);
     
     StudentService scr=new StudentService();
      List<Students> l=scr.fetchByPass(username, password);
      
      if(!l.isEmpty()) {
    	  RequestDispatcher dispatcher=  req.getRequestDispatcher("home.jsp");
    		 dispatcher.forward(req, resp);
      }
//      if(username.equals(getInitParameter(username))  && password.equals(getInitParameter(password))) {}
      
      else {
    	    PrintWriter out = resp.getWriter();
    	    out.println("<h1 style='color:red; text-align:center;'> Invalid Credentials </h1>");

    	    RequestDispatcher dispatcher = req.getRequestDispatcher("login.jsp");
    	    dispatcher.include(req, resp);
    	}
	
	}
}
