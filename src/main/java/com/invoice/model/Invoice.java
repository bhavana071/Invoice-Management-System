package com.invoice.model;

import java.math.BigDecimal;
import java.sql.Date;

public class Invoice {
    private int invoiceId;
    private int customerId;
    private Date invoiceDate;
    private BigDecimal totalAmount;
    private String paymentStatus;
    private String customerName; // For display purposes
    
    // Constructors
    public Invoice() {}
    
    public Invoice(int customerId, Date invoiceDate, BigDecimal totalAmount, String paymentStatus) {
        this.customerId = customerId;
        this.invoiceDate = invoiceDate;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
    }
    
    // Getters and Setters
    public int getInvoiceId() { return invoiceId; }
    public void setInvoiceId(int invoiceId) { this.invoiceId = invoiceId; }
    
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    
    public Date getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(Date invoiceDate) { this.invoiceDate = invoiceDate; }
    
    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }
    
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
}
