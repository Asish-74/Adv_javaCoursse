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

@WebServlet("/register")
public class Demo extends HttpServlet {
	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter pr = res.getWriter();

            int id = Integer.parseInt(req.getParameter("id"));
            String name = req.getParameter("name");
            int age = Integer.parseInt(req.getParameter("age"));
            String password=req.getParameter("password");
            String confrimpassword=req.getParameter("confrimpassword");
            

            Students student = new Students();
            student.setId(id);
            student.setName(name);
            student.setAge(age);
            student.setPassword(password);
            student.setConfrimpassword(confrimpassword);

            StudentService scr = new StudentService();
            int result = scr.save(student);
//            pr.println("<html><head>");
//            pr.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css'>");
//            pr.println("</head><body class='container mt-4'>");
//
//            if (result > 0) {
//                pr.println("<h2 class='text-success text-center'>Data Saved Successfully</h2>");
//                List<Students> list = scr.fetchall();
//
//                // ✅ Bootstrap Table
//                pr.println("<table class='table table-bordered table-striped  text-center w-75 mx-auto'>");
//                pr.println("<thead class='table-primary'><tr><th>ID</th><th>Name</th><th>Age</th> <th>password</th></tr></thead><tbody>");
//                for (Students s : list) {
//                    pr.println("<tr><td>" + s.getId() + "</td><td>" + s.getName() + "</td><td>" + s.getAge() + "</td></tr>");
//                }
//                pr.println("</tbody></table>");
//            } else {
//                pr.println("<h2 class='text-danger text-center'>Data Not Saved</h2>");
//            }
//
//            pr.println("</body></html>");
            
            if (result > 0) {
                // ✅ Registration successful → Redirect to login page
//                res.sendRedirect("login.jsp");  // or "login" servlet
            	RequestDispatcher dispatcher =req.getRequestDispatcher("login.jsp");
            	dispatcher.forward(req, res);
            } else {
                // ✅ If failed → Show error
                PrintWriter pr1 = res.getWriter();
                pr1.println("<h1 style='color:red;text-align:center;'>Registration Failed</h1>");
            	RequestDispatcher dispatcher1 =req.getRequestDispatcher("index.jsp");
            	dispatcher1.include(req, res);
//                res.sendRedirect("index.jsp");
            }

        
    }
}
