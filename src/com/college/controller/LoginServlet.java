package com.college.controller;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import com.college.dao.StudentDAO;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req,HttpServletResponse res)
    throws ServletException,IOException{
        String email=req.getParameter("email");
        String pass=req.getParameter("password");

        StudentDAO dao=new StudentDAO();

        if(dao.login(email,pass)){
            HttpSession session=req.getSession();
            session.setAttribute("user",email);
            res.sendRedirect("dashboard.jsp");
        }else{
            res.getWriter().println("Login Failed");
        }
    }
}