package com.college.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import com.college.dao.StudentDAO;

public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String pass = req.getParameter("password");

        StudentDAO dao = new StudentDAO();

        if (dao.register(name, email, pass)) {
            res.sendRedirect("login.jsp");
        } else {
            res.getWriter().println("Error");
        }
    }
}