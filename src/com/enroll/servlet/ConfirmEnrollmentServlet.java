package com.enroll.servlet;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import com.enroll.dao.EnrollmentDao;
import com.enroll.model.Student;
import com.enroll.model.Course;
import com.enroll.util.DBUtil;
import java.io.IOException;
import java.util.List;

@WebServlet("/confirmEnrollment")
public class ConfirmEnrollmentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        Student s = (Student) session.getAttribute("student");
        if(s==null){ resp.sendRedirect("student/login.html"); return; }
        List<Course> cart = (List<Course>) session.getAttribute("cart");
        if(cart==null || cart.isEmpty()){ resp.getWriter().println("Cart empty"); return; }
        EnrollmentDao ed = new EnrollmentDao(DBUtil.getConnection());
        boolean all=true;
        for(Course c: cart){
            boolean ok = ed.enroll(s.getId(), c.getId());
            if(!ok) all=false;
        }
        if(all){
            session.removeAttribute("cart");
            resp.getWriter().println("Enrollment successful");
        } else resp.getWriter().println("Some enrollments failed");
    }
}
