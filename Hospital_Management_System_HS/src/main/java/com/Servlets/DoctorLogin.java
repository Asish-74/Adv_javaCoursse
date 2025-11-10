package com.Servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.PseudoColumnUsage;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.Entity.Doctor;
import com.Services.DoctorServices;

@WebServlet("/DoctorLogin")
public class DoctorLogin extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String email = req.getParameter("email");
	String password=req.getParameter("password");
	
//	doctor.setDemail(email);
//	doctor.setDpassword(password);
	DoctorServices services= new DoctorServices();
	Doctor doctor=services.fetch(email, password);
	  PrintWriter pr = resp.getWriter();
    if (doctor != null) {
        HttpSession session = req.getSession();
        session.setAttribute("doctorName", doctor.getDname());
        session.setAttribute("doctorEmail", doctor.getDemail());
        resp.sendRedirect("doctorDashboard.jsp");
    } else {
        pr.println("<div style='color:red;text-align:center;margin-top:20px;'>❌ Invalid email or password!</div>");
        RequestDispatcher dispatcher = req.getRequestDispatcher("doctorLogin.jsp");
        dispatcher.include(req, resp); // include the same login page
    }

}
}
