package school.student.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import school_management_entity.Students;
import school_management_services.StudentService;

@WebServlet("/registers")
public class RegisterStudent  extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("id"));
		String name =req.getParameter("name");
		int age = Integer.parseInt(req.getParameter("age"));
		
		System.out.println(id+"  " +name+" "+age);
		
		Students students= new Students();
		students.setId(id);
		students.setName(name);
		students.setAge(age);
		
		StudentService service= new StudentService();
		int save=service.save(students);
		if(save!=0) {
			System.out.println("data saved.....");
			RequestDispatcher dispatcher=req.getRequestDispatcher("login.jsp");
			dispatcher.forward(req, resp);
		}
	}

}
