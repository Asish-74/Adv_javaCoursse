package demoServlet3.controller;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Test extends HttpServlet  {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		ServletContext context=getServletContext();
		String company=context.getInitParameter("companyname");
		String username=context.getInitParameter("user");
		String pswd=context.getInitParameter("password");
		System.out.println(company);
		System.out.println(username);
		System.out.println(pswd);
	}
}

