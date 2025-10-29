package com.enroll.servlet;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import com.enroll.dao.StudentDao;
import com.enroll.model.Student;
import com.enroll.util.DBUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email=req.getParameter("email");
        String pass=req.getParameter("password");
        StudentDao dao = new StudentDao(DBUtil.getConnection());
        Student s = dao.login(email, pass);
        if(s!=null){
            HttpSession session = req.getSession();
            session.setAttribute("student", s);
            resp.sendRedirect("student/home.jsp");
        } else {
            resp.getWriter().println("Invalid credentials");
        }
    }
}
