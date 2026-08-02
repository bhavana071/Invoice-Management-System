package com.invoice.servlet;

import com.invoice.dao.InvoiceDAO;
import com.invoice.model.Invoice;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;

@WebServlet("/UpdateInvoiceServlet")
public class UpdateInvoiceServlet extends HttpServlet {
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
            Invoice invoice = invoiceDAO.getInvoiceById(invoiceId);
            request.setAttribute("invoice", invoice);
        }
        
        request.setAttribute("customers", invoiceDAO.getAllCustomers());
        request.getRequestDispatcher("updateInvoice.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedIn") == null) {
            response.sendRedirect("login.html");
            return;
        }
        
        try {
            int invoiceId = Integer.parseInt(request.getParameter("invoiceId"));
            int customerId = Integer.parseInt(request.getParameter("customerId"));
            Date invoiceDate = Date.valueOf(request.getParameter("invoiceDate"));
            BigDecimal totalAmount = new BigDecimal(request.getParameter("totalAmount"));
            String paymentStatus = request.getParameter("paymentStatus");
            
            Invoice invoice = new Invoice(customerId, invoiceDate, totalAmount, paymentStatus);
            invoice.setInvoiceId(invoiceId);
            
            if (invoiceDAO.updateInvoice(invoice)) {
                response.sendRedirect("ViewInvoiceServlet");
            } else {
                request.setAttribute("errorMessage", "Failed to update invoice.");
                request.setAttribute("invoice", invoice);
                request.setAttribute("customers", invoiceDAO.getAllCustomers());
                request.getRequestDispatcher("updateInvoice.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Error: " + e.getMessage());
            request.getRequestDispatcher("updateInvoice.jsp").forward(request, response);
        }
    }
}
