package com.enroll.servlet;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import com.enroll.model.Student;
import com.enroll.dao.StudentDao;
import com.enroll.util.DBUtil;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String pass = req.getParameter("password");
        Student s = new Student(name,email,pass);
        StudentDao dao = new StudentDao(DBUtil.getConnection());
        boolean ok = dao.registerStudent(s);
        if(ok) resp.sendRedirect("student/login.html");
        else resp.getWriter().println("Registration failed. Try again.");
    }
}
