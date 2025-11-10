package com.Servlets;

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
import com.Entity.Admin;
import com.Services.AdminServices;

@WebServlet("/AdminLogin")
public class AdminLogin extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Fetch email and password from form
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        // Create service object and fetch admin list
        AdminServices services = new AdminServices();
        List<Admin> list = services.fetch(email, password);

        // If admin credentials are valid
        if (!list.isEmpty()) {
            // Create session and store email
            HttpSession httpSession = req.getSession();
            httpSession.setAttribute("email", email);

            // Forward to dashboard
            RequestDispatcher dispatcher = req.getRequestDispatcher("AdminDashboard.jsp");
            dispatcher.forward(req, resp);
        } else {
            // Invalid credentials
            resp.setContentType("text/html");
            PrintWriter pr = resp.getWriter();
            pr.println("<h5 style='color:red;text-align:center;'>Invalid credentials! Please try again.</h5>");

            // Include login page again
            RequestDispatcher dispatcher = req.getRequestDispatcher("AdminLogin.jsp");
            dispatcher.include(req, resp);
        }
    }
}
