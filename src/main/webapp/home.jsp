<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    if (session == null || session.getAttribute("loggedIn") == null) {
        response.sendRedirect("login.html");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Invoice Management System - Home</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <%@ include file="includes/navigation.jsp" %>
    
    <div class="container">
        <div class="welcome-section">
            <h1>Welcome to Invoice Management System</h1>
            <p>Manage your invoices efficiently with our comprehensive system.</p>
        </div>
        
        <div class="dashboard">
            <div class="dashboard-card">
                <h3>Create New Invoice</h3>
                <p>Add a new invoice to the system</p>
                <a href="CreateInvoiceServlet" class="btn-primary">Create Invoice</a>
            </div>
            
            <div class="dashboard-card">
                <h3>View All Invoices</h3>
                <p>Browse and manage existing invoices</p>
                <a href="ViewInvoiceServlet" class="btn-primary">View Invoices</a>
            </div>
            
            <div class="dashboard-card">
                <h3>System Statistics</h3>
                <p>View system statistics and reports</p>
                <a href="#" class="btn-secondary">Coming Soon</a>
            </div>
        </div>
    </div>
</body>
</html>
