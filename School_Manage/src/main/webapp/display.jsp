<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*, school_management_entity.Students, school_management_services.StudentService"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>All Students | Techno School</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm">
        <div class="container">
            <a class="navbar-brand fw-bold" href="index.jsp">Techno School</a>
        </div>
    </nav>

    <div class="container mt-5">
        <div class="card shadow-lg border-0 rounded-3">
            <div class="card-body p-4">
                <h2 class="text-center text-primary mb-4 fw-bold">All Students</h2>

               <%
               StudentService service= new StudentService();
               List<Students>l = service.fetchall();
               %>

               <div class="table-responsive">
                   <table class="table table-striped table-hover table-bordered text-center align-middle">
                      <thead class="table-primary">
                          <tr class="">
                              <th>ID</th>
                              <th>NAME</th>
                              <th>AGE</th>
                              <th>Action</th>
                          </tr>
                      </thead>
                      
                      <tbody>
                      <%
                      while(!l.isEmpty()){
                          for(Students s:l){  %>
                          <tr>
                              <td><%= s.getId() %></td>
                              <td><%= s.getName() %></td>
                              <td><%= s.getAge() %></td>
                              <td>
                              <div class="d-flex" style="width: 50px">
                              <form action="update.jsp">
                               <input type ="submit" value="edit" class="btn btn-primary ms-5">
                              </form>
                              <form action="">
                              <input type ="submit" value="delete" class="btn btn-danger ms-5">
                              </form>
                              </div>
                              
                              </td>
                          </tr>  
                          <%
                          }
                          %>
                      <%
                          return;
                      }
                      %>
                      </tbody>
                   </table>
               </div>

                <div class="text-center mt-4">
                    <a href="index.jsp" class="btn btn-primary">Back to Home</a>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
