package com.invoice.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String rollNumber = request.getParameter("rollNumber");
        String password = request.getParameter("password");
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        // Validate credentials (roll number should match password)
        if (rollNumber != null && rollNumber.equals(password)) {
            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("rollNumber", rollNumber);
            session.setAttribute("loggedIn", true);
            session.setMaxInactiveInterval(30 * 60); // 30 minutes
            
            // Redirect to home page
            response.sendRedirect("home.jsp");
        } else {
            // Login failed
            request.setAttribute("errorMessage", "Invalid roll number or password. Roll number should match password.");
            request.getRequestDispatcher("login.html").forward(request, response);
        }
    }
}
