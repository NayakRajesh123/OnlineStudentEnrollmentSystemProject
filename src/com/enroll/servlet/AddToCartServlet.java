package com.enroll.servlet;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import com.enroll.dao.CourseDao;
import com.enroll.model.Course;
import com.enroll.util.DBUtil;
import java.io.IOException;
import java.util.*;

@WebServlet("/addToCart")
public class AddToCartServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String sid = req.getParameter("courseId");
        int id = Integer.parseInt(sid);
        CourseDao cdao = new CourseDao(DBUtil.getConnection());
        Course c = cdao.getCourseById(id);
        HttpSession session = req.getSession();
        List<Course> cart = (List<Course>) session.getAttribute("cart");
        if(cart==null){ cart = new ArrayList<>(); session.setAttribute("cart", cart); }
        cart.add(c);
        resp.sendRedirect("cart.jsp");
    }
}
