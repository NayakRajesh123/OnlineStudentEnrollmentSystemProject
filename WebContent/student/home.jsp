<%@ page import="com.enroll.model.Student" %>
<%
  Student s = (Student) session.getAttribute("student");
  if(s==null){ response.sendRedirect("/OnlineStudentEnrollmentSystem/student/login.html"); return;}
%>
<!DOCTYPE html>
<html><head><meta charset="utf-8"/><title>Student Home</title></head>
<body>
<h2>Welcome, <%=s.getName()%></h2>
<a href="../viewCourses.jsp">View Courses</a> | <a href="../myEnrollments">My Enrollments</a> | <a href="../logout">Logout</a>
</body></html>
