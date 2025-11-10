package controller;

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

import Entity.User;
import Services.UserServices;

@WebServlet("/login")
public class login extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		User user = new User();
		user.setEmail(email);
		user.setPassword(password);

		UserServices usc = new UserServices();
		List<User> l = usc.fetchByPassword(email, password);

		HttpSession httpSession = req.getSession();
		httpSession.setAttribute("userEmail", user.getEmail());
		httpSession.setAttribute("userPassword", user.getPassword());
		if (!l.isEmpty()) {
			RequestDispatcher dispatcher = req.getRequestDispatcher("home.jsp");
			dispatcher.forward(req, resp);
		} else {
//			 RequestDispatcher dispatcher = req.getRequestDispatcher("");
//	   	    dispatcher.include(req, resp);
			PrintWriter pr = resp.getWriter();
			pr.println("<h1 style='color:red;text-align:center;'>Login Failed</h1>");
			RequestDispatcher dispatcher1 = req.getRequestDispatcher("login.jsp");
			dispatcher1.include(req, resp);
		}
	}
}
