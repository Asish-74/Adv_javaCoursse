package demoServlet3.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Tringle  extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int base = Integer.parseInt(req.getParameter("base"));
		int height = Integer.parseInt(req.getParameter("height"));
		ServletConfig config = getServletConfig();
		double half = Double.parseDouble(config.getInitParameter("half"));
		double result = half*base* height  ;

		RequestDispatcher dispatcher = req.getRequestDispatcher("home.jsp");
		dispatcher.include(req, resp);

		PrintWriter pr = resp.getWriter();
		pr.println("<h2 style='color:white; text-align:center;'>"+"area of Tringle : "+result+"</h2>");
	}
}
