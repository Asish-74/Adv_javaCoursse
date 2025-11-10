package demoServlet2.controler;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import demoServlet2.enity.User;
import demoServlet2.services.userServices;

@WebServlet("/login")
public class loginServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		userServices scr=  new userServices();
		scr.fetchByPass(email, password);
		
		 List<User> l=scr.fetchByPass(email, password);
		 
		 HttpSession httpSession=req.getSession();
		 httpSession.setAttribute("email",email);

		 if(!l.isEmpty()) {
			 RequestDispatcher dispatcher=  req.getRequestDispatcher("home.jsp");
    		 dispatcher.forward(req, resp);
		 }
		 else {
			 RequestDispatcher dispatcher = req.getRequestDispatcher("error.jsp");
	    	    dispatcher.include(req, resp);
			 RequestDispatcher dispatcher1 = req.getRequestDispatcher("login.jsp");
	    	 dispatcher1.include(req, resp);
		 }
		
	}
}
