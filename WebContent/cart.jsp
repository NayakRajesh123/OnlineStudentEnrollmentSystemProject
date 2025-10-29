<%@ page import="java.util.*,com.enroll.model.Course" %>
<%
    List<Course> cart = (List<Course>) session.getAttribute("cart");
    if(cart==null) cart = new ArrayList<>();
%>
<!DOCTYPE html>
<html><head><meta charset="utf-8"/><title>Cart</title></head>
<body>
<h2>Enrollment Cart</h2>
<table border="1">
<tr><th>Name</th><th>Fee</th></tr>
<%
double total=0;
for(Course c:cart){ %>
<tr><td><%=c.getName()%></td><td><%=c.getFee()%></td></tr>
<% total+=c.getFee(); } %>
</table>
<p>Total: <%=total%></p>
<form action="confirmEnrollment" method="post"><button type="submit">Confirm Enrollment</button></form>
</body></html>
