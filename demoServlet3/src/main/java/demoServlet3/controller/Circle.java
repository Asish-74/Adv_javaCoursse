package demoServlet3.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class Circle extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int radius = Integer.parseInt(req.getParameter("radius"));
		ServletConfig config = getServletConfig();
		double pi = Double.parseDouble(config.getInitParameter("pi"));
		double result = pi * radius * radius;

		RequestDispatcher dispatcher = req.getRequestDispatcher("home.jsp");
		dispatcher.include(req, resp);
		
		ServletContext context=getServletContext();
		String company=context.getInitParameter("companyname");
		String username=context.getInitParameter("user");
		String pswd=context.getInitParameter("password");
		System.out.println(company);
		System.out.println(username);
		System.out.println(pswd);
		
		PrintWriter pr = resp.getWriter();
		pr.println("<h2 style='color:white;text-align:center;'>"+"area of circle : "+result+"</h2>");
	}
}