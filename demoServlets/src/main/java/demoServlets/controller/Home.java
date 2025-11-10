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

@WebServlet("/home")
public class Home extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        StudentService scr = new StudentService();
        List<Students> list = scr.fetchall();
        
        
      
        RequestDispatcher dispatcher= req.getRequestDispatcher("home.jsp");
        dispatcher.include(req, resp);

        PrintWriter pr = resp.getWriter();

        pr.println("<html><head>");
        pr.println("<link rel='stylesheet' href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css'>");
        pr.println("</head><body class='container mt-4'>");

        if (!list.isEmpty()) {
            pr.println("<h2 class='text-success text-center'>All Students Data</h2>");
            pr.println("<table class='table table-bordered table-striped text-center w-75 mx-auto'>");
            pr.println("<thead class='table-primary'><tr><th>ID</th><th>Name</th><th>Age</th></tr></thead><tbody>");

            for (Students s : list) {
                pr.println("<tr><td>" + s.getId() + "</td><td>" + s.getName() + "</td><td>" + s.getAge() + "</td></tr>");
            }

            pr.println("</tbody></table>");
        } else {
            pr.println("<h2 class='text-danger text-center'>No Data Found</h2>");
        }

        pr.println("</body></html>");
        RequestDispatcher dispatcher2= req.getRequestDispatcher("footer.jsp");
        dispatcher2.include(req, resp);
        
    }
}
