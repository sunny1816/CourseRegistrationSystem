package com.college.controller;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class LogoutServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req,HttpServletResponse res)
    throws IOException{
        HttpSession s=req.getSession(false);
        if(s!=null) s.invalidate();
        res.sendRedirect("login.jsp");
    }
}