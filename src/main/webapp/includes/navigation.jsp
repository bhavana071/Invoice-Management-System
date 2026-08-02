<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<nav class="navbar">
    <div class="nav-container">
        <div class="nav-brand">
            <h2>Invoice Management System</h2>
        </div>
        <ul class="nav-menu">
            <li><a href="home.jsp">Home</a></li>
            <li><a href="CreateInvoiceServlet">Create Invoice</a></li>
            <li><a href="ViewInvoiceServlet">View Invoices</a></li>
            <li><a href="logout.jsp">Logout</a></li>
        </ul>
        <div class="user-info">
            Welcome, <%= session.getAttribute("rollNumber") %>
        </div>
    </div>
</nav>
