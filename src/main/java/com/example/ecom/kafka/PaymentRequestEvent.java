package com.example.ecom.kafka;

import java.util.UUID;

public class PaymentRequestEvent {
    private String orderId;
    private String fromAccount;
    private String toAccount;
    private double amount;
    private String correlationId;

    public PaymentRequestEvent() {
        this.correlationId = UUID.randomUUID().toString();
    }

    public PaymentRequestEvent(String orderId, String fromAccount, String toAccount, double amount) {
        this.orderId = orderId;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.correlationId = UUID.randomUUID().toString();
    }

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getFromAccount() {
		return fromAccount;
	}

	public void setFromAccount(String fromAccount) {
		this.fromAccount = fromAccount;
	}

	public String getToAccount() {
		return toAccount;
	}

	public void setToAccount(String toAccount) {
		this.toAccount = toAccount;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getCorrelationId() {
		return correlationId;
	}

	public void setCorrelationId(String correlationId) {
		this.correlationId = correlationId;
	}


}

