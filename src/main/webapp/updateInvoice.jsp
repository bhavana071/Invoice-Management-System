<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.invoice.model.Invoice" %>
<%@ page import="com.invoice.model.Customer" %>
<%
    if (session == null || session.getAttribute("loggedIn") == null) {
        response.sendRedirect("login.html");
        return;
    }
    Invoice invoice = (Invoice) request.getAttribute("invoice");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Update Invoice</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <%@ include file="includes/navigation.jsp" %>
    
    <div class="container">
        <h2>Update Invoice</h2>
        
        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="error-message">
                <%= request.getAttribute("errorMessage") %>
            </div>
        <% } %>
        
        <% if (invoice != null) { %>
        <form action="UpdateInvoiceServlet" method="post" class="invoice-form">
            <input type="hidden" name="invoiceId" value="<%= invoice.getInvoiceId() %>">
            
            <div class="form-group">
                <label for="customerId">Customer:</label>
                <select id="customerId" name="customerId" required>
                    <%
                        List<Customer> customers = (List<Customer>) request.getAttribute("customers");
                        if (customers != null) {
                            for (Customer customer : customers) {
                                String selected = (customer.getCustomerId() == invoice.getCustomerId()) ? "selected" : "";
                    %>
                        <option value="<%= customer.getCustomerId() %>" <%= selected %>>
                            <%= customer.getCustomerName() %> - <%= customer.getCustomerEmail() %>
                        </option>
                    <%
                            }
                        }
                    %>
                </select>
            </div>
            
            <div class="form-group">
                <label for="invoiceDate">Invoice Date:</label>
                <input type="date" id="invoiceDate" name="invoiceDate" 
                       value="<%= invoice.getInvoiceDate() %>" required>
            </div>
            
            <div class="form-group">
                <label for="totalAmount">Total Amount:</label>
                <input type="number" id="totalAmount" name="totalAmount" 
                       step="0.01" min="0" value="<%= invoice.getTotalAmount() %>" required>
            </div>
            
            <div class="form-group">
                <label for="paymentStatus">Payment Status:</label>
                <select id="paymentStatus" name="paymentStatus" required>
                    <option value="Pending" <%= "Pending".equals(invoice.getPaymentStatus()) ? "selected" : "" %>>Pending</option>
                    <option value="Paid" <%= "Paid".equals(invoice.getPaymentStatus()) ? "selected" : "" %>>Paid</option>
                    <option value="Overdue" <%= "Overdue".equals(invoice.getPaymentStatus()) ? "selected" : "" %>>Overdue</option>
                    <option value="Cancelled" <%= "Cancelled".equals(invoice.getPaymentStatus()) ? "selected" : "" %>>Cancelled</option>
                </select>
            </div>
            
            <div class="form-actions">
                <input type="submit" value="Update Invoice" class="btn-primary">
                <a href="ViewInvoiceServlet" class="btn-secondary">Cancel</a>
            </div>
        </form>
        <% } else { %>
            <p class="error-message">Invoice not found.</p>
            <a href="ViewInvoiceServlet" class="btn-primary">Back to Invoices</a>
        <% } %>
    </div>
</body>
</html>
