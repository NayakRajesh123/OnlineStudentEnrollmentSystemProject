package com.enroll.servlet;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import com.enroll.model.Course;
import com.enroll.dao.CourseDao;
import com.enroll.util.DBUtil;

@WebServlet("/admin/addCourse")
public class AddCourseServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String desc = req.getParameter("description");
        double fee = Double.parseDouble(req.getParameter("fee"));
        Course c = new Course(name, desc, fee);
        CourseDao dao = new CourseDao(DBUtil.getConnection());
        boolean ok = dao.addCourse(c);
        if(ok) resp.sendRedirect("../viewCourses.jsp");
        else resp.getWriter().println("Failed to add course");
    }
}
