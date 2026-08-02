<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.invoice.model.Invoice" %>
<%
    if (session == null || session.getAttribute("loggedIn") == null) {
        response.sendRedirect("login.html");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>View Invoices</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <%@ include file="includes/navigation.jsp" %>
    
    <div class="container">
        <h2>All Invoices</h2>
        
        <div class="table-container">
            <table class="invoice-table">
                <thead>
                    <tr>
                        <th>Invoice ID</th>
                        <th>Customer Name</th>
                        <th>Invoice Date</th>
                        <th>Total Amount</th>
                        <th>Payment Status</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        List<Invoice> invoices = (List<Invoice>) request.getAttribute("invoices");
                        if (invoices != null && !invoices.isEmpty()) {
                            for (Invoice invoice : invoices) {
                    %>
                        <tr>
                            <td><%= invoice.getInvoiceId() %></td>
                            <td><%= invoice.getCustomerName() %></td>
                            <td><%= invoice.getInvoiceDate() %></td>
                            <td>$<%= invoice.getTotalAmount() %></td>
                            <td>
                                <span class="status-badge status-<%= invoice.getPaymentStatus().toLowerCase() %>">
                                    <%= invoice.getPaymentStatus() %>
                                </span>
                            </td>
                            <td class="actions">
                                <a href="UpdateInvoiceServlet?id=<%= invoice.getInvoiceId() %>" class="btn-edit">Edit</a>
                                <a href="DeleteInvoiceServlet?id=<%= invoice.getInvoiceId() %>" 
                                   class="btn-delete" 
                                   onclick="return confirm('Are you sure you want to delete this invoice?')">Delete</a>
                            </td>
                        </tr>
                    <%
                            }
                        } else {
                    %>
                        <tr>
                            <td colspan="6" class="no-data">No invoices found</td>
                        </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
        </div>
        
        <div class="actions-section">
            <a href="CreateInvoiceServlet" class="btn-primary">Create New Invoice</a>
        </div>
    </div>
</body>
</html>
