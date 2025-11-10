package com.Servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.Entity.Doctor;
import com.Services.DoctorServices;

@WebServlet("/doctorRegister") 
public class DoctorRegister extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String cpassword = req.getParameter("cpassword");
        String specialization = req.getParameter("specialization");
        String adminEmail = req.getParameter("adminEmail");

        PrintWriter pr = resp.getWriter();

        if (!password.equals(cpassword)) {
            pr.println("<h3 style='color:red;text-align:center;'>❌ Passwords do not match!</h3>");
            RequestDispatcher dispatcher = req.getRequestDispatcher("doctorRegister.jsp");
            dispatcher.include(req, resp);
            return;
        }

        Doctor doctor = new Doctor();
        doctor.setDname(name);
        doctor.setDemail(email);
        doctor.setDpassword(password);
        doctor.setSpecialist(specialization);

        DoctorServices services = new DoctorServices();
        services.save(doctor, adminEmail);

        pr.println("<h3 style='color:green;text-align:center;'>✅ Doctor Registered Successfully!</h3>");
        RequestDispatcher dispatcher = req.getRequestDispatcher("doctorLogin.jsp");
        dispatcher.forward(req, resp);
    }
}
