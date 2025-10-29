<%@ page import="com.enroll.model.Admin" %>
<%
  String admin = (String) session.getAttribute("admin");
  if(admin==null){ response.sendRedirect("/OnlineStudentEnrollmentSystem/admin/login.html"); return;}
%>
<!DOCTYPE html>
<html><head><meta charset="utf-8"/><title>Admin Home</title></head>
<body>
<h2>Admin Panel</h2>
<a href="addCourse.html">Add Course</a> | <a href="../viewCourses.jsp">View Courses</a> | <a href="../logout">Logout</a>
</body></html>
