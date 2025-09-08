package com.example.ecom.kafka;

public class PaymentResponseEvent {
    private String orderId;
    private String status;
    private String message;
    private String correlationId;
    private double amount;
    private String transactionId; 

    public PaymentResponseEvent() {}

    public PaymentResponseEvent(String orderId, String status, String message,
                                String correlationId, double amount, String transactionId) {
        this.orderId = orderId;
        this.status = status;
        this.message = message;
        this.correlationId = correlationId;
        this.amount = amount;
        this.transactionId = transactionId;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }
}
