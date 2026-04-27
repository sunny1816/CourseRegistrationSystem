package com.college.controller;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import com.college.dao.CourseDAO;

public class AdminServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse res)
    throws IOException{
        String course=req.getParameter("course");
        CourseDAO dao=new CourseDAO();
        dao.addCourse(course);
        res.sendRedirect("admin.jsp");
    }
}