package com.invoice.dao;

import com.invoice.model.Invoice;
import com.invoice.model.Customer;
import com.invoice.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InvoiceDAO {
    
    public boolean createInvoice(Invoice invoice) {
        String sql = "INSERT INTO Invoice (customer_id, invoice_date, total_amount, payment_status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, invoice.getCustomerId());
            stmt.setDate(2, invoice.getInvoiceDate());
            stmt.setBigDecimal(3, invoice.getTotalAmount());
            stmt.setString(4, invoice.getPaymentStatus());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Invoice> getAllInvoices() {
        List<Invoice> invoices = new ArrayList<>();
        String sql = "SELECT i.*, c.customer_name FROM Invoice i JOIN Customer c ON i.customer_id = c.customer_id ORDER BY i.invoice_id DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Invoice invoice = new Invoice();
                invoice.setInvoiceId(rs.getInt("invoice_id"));
                invoice.setCustomerId(rs.getInt("customer_id"));
                invoice.setInvoiceDate(rs.getDate("invoice_date"));
                invoice.setTotalAmount(rs.getBigDecimal("total_amount"));
                invoice.setPaymentStatus(rs.getString("payment_status"));
                invoice.setCustomerName(rs.getString("customer_name"));
                invoices.add(invoice);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return invoices;
    }
    
    public Invoice getInvoiceById(int invoiceId) {
        String sql = "SELECT i.*, c.customer_name FROM Invoice i JOIN Customer c ON i.customer_id = c.customer_id WHERE i.invoice_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, invoiceId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Invoice invoice = new Invoice();
                invoice.setInvoiceId(rs.getInt("invoice_id"));
                invoice.setCustomerId(rs.getInt("customer_id"));
                invoice.setInvoiceDate(rs.getDate("invoice_date"));
                invoice.setTotalAmount(rs.getBigDecimal("total_amount"));
                invoice.setPaymentStatus(rs.getString("payment_status"));
                invoice.setCustomerName(rs.getString("customer_name"));
                return invoice;
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public boolean updateInvoice(Invoice invoice) {
        String sql = "UPDATE Invoice SET customer_id = ?, invoice_date = ?, total_amount = ?, payment_status = ? WHERE invoice_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, invoice.getCustomerId());
            stmt.setDate(2, invoice.getInvoiceDate());
            stmt.setBigDecimal(3, invoice.getTotalAmount());
            stmt.setString(4, invoice.getPaymentStatus());
            stmt.setInt(5, invoice.getInvoiceId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public boolean deleteInvoice(int invoiceId) {
        String sql = "DELETE FROM Invoice WHERE invoice_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, invoiceId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Customer> getAllCustomers() {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT * FROM Customer ORDER BY customer_name";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Customer customer = new Customer();
                customer.setCustomerId(rs.getInt("customer_id"));
                customer.setCustomerName(rs.getString("customer_name"));
                customer.setCustomerEmail(rs.getString("customer_email"));
                customer.setCustomerPhone(rs.getString("customer_phone"));
                customers.add(customer);
            }
        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return customers;
    }
}
