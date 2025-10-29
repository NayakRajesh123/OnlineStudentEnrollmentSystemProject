package com.enroll.servlet;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import com.enroll.dao.CourseDao;
import com.enroll.util.DBUtil;

@WebServlet("/admin/login")
public class AdminLoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String user=req.getParameter("username");
        String pass=req.getParameter("password");
        // Very simple admin auth for demo
        if("admin".equals(user) && "admin123".equals(pass)){
            HttpSession session = req.getSession();
            session.setAttribute("admin", user);
            resp.sendRedirect("home.jsp");
        } else {
            resp.getWriter().println("Invalid admin credentials");
        }
    }
}
