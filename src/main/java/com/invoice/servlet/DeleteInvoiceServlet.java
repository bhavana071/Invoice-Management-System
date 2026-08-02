package com.invoice.servlet;

import com.invoice.dao.InvoiceDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/DeleteInvoiceServlet")
public class DeleteInvoiceServlet extends HttpServlet {
    private InvoiceDAO invoiceDAO = new InvoiceDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedIn") == null) {
            response.sendRedirect("login.html");
            return;
        }
        
        String idParam = request.getParameter("id");
        if (idParam != null) {
            int invoiceId = Integer.parseInt(idParam);
            if (invoiceDAO.deleteInvoice(invoiceId)) {
                request.setAttribute("successMessage", "Invoice deleted successfully!");
            } else {
                request.setAttribute("errorMessage", "Failed to delete invoice.");
            }
        }
        
        response.sendRedirect("ViewInvoiceServlet");
    }
}
