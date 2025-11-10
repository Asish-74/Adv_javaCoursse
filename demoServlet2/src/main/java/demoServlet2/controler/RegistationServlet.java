package demoServlet2.controler;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import demoServlet2.enity.User;
import demoServlet2.services.userServices;

@WebServlet("/Register")
public class RegistationServlet extends HttpServlet {
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    int account_number = (int)(Math.random() * 100000);
	String name=req.getParameter("name");
	int age=Integer.parseInt(req.getParameter("age"));
	String gender=req.getParameter("gender");
	long mobile=Long.parseLong(req.getParameter("mobile"));
	String email= req.getParameter("email");
	String password=req.getParameter("password");
	String confirmPassword=req.getParameter("confirmPassword");
	String branch_name=req.getParameter("branch_name");
	
	if (!password.equals(confirmPassword)) {
		PrintWriter pr1 = resp.getWriter();
        pr1.println("<h1 style='color:red;text-align:center;'>Password not Matched</h1>");
    	RequestDispatcher dispatcher1 =req.getRequestDispatcher("index.jsp");
    	dispatcher1.include(req, resp);
        return;
    }
	
	User user=new User(account_number, name, age, gender, mobile, email,password, branch_name, 0.0);
	
	userServices service= new userServices();
	int result=service.save(user);
	if(result>0) {
		RequestDispatcher dispatcher =req.getRequestDispatcher("login.jsp");
    	dispatcher.forward(req, resp);
	}else {
        // ✅ If failed → Show error
//        PrintWriter pr1 = resp.getWriter();
//        pr1.println("<h1 style='color:red;text-align:center;'>Registration Failed</h1>");
		RequestDispatcher dispatcher1 =req.getRequestDispatcher("error.jsp");
    	dispatcher1.include(req, resp);
    	RequestDispatcher dispatcher2 =req.getRequestDispatcher("index.jsp");
    	dispatcher2.include(req, resp);
//        res.sendRedirect("index.jsp");
    }
	
}
}
