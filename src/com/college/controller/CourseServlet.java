package com.college.controller;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import com.college.dao.RegistrationDAO;

public class CourseServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse res)
    throws IOException{
        int studentId=Integer.parseInt(req.getParameter("studentId"));
        int courseId=Integer.parseInt(req.getParameter("courseId"));

        RegistrationDAO dao=new RegistrationDAO();
        dao.registerCourse(studentId,courseId);

        new Thread(() -> System.out.println("Course Registered")).start();

        res.sendRedirect("dashboard.jsp");
    }
}