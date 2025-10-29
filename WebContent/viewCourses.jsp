<%@ page import="java.util.*,com.enroll.dao.CourseDao,com.enroll.model.Course,com.enroll.util.DBUtil" %>
<%
    CourseDao dao = new CourseDao(DBUtil.getConnection());
    List<Course> list = dao.getAllCourses();
%>
<!DOCTYPE html>
<html><head><meta charset="utf-8"/><title>Courses</title></head>
<body>
<h2>Available Courses</h2>
<table border="1">
<tr><th>ID</th><th>Name</th><th>Fee</th><th>Action</th></tr>
<%
for(Course c : list) {
%>
<tr>
<td><%=c.getId()%></td>
<td><%=c.getName()%></td>
<td><%=c.getFee()%></td>
<td><a href="addToCart?courseId=<%=c.getId()%>">Add to Cart</a></td>
</tr>
<% } %>
</table>
</body></html>
