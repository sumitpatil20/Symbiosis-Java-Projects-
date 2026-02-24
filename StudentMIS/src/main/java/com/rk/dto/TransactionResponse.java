package com.rk.dto;


import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

@Component
public class TransactionResponse {
	private int senderAccountNumber;
	private int receiverAccountNumber;
	private LocalDateTime transactionDateTime;
	private String transactionId;
	private String status;
	public int getSenderAccountNumber() {
		return senderAccountNumber;
	}
	public void setSenderAccountNumber(int senderAccountNumber) {
		this.senderAccountNumber = senderAccountNumber;
	}
	public int getReceiverAccountNumber() {
		return receiverAccountNumber;
	}
	public void setReceiverAccountNumber(int receiverAccountNumber) {
		this.receiverAccountNumber = receiverAccountNumber;
	}
	public LocalDateTime getTransactionDateTime() {
		return transactionDateTime;
	}
	public void setTransactionDateTime(LocalDateTime transactionDateTime) {
		this.transactionDateTime = transactionDateTime;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public TransactionResponse(int senderAccountNumber, int receiverAccountNumber, LocalDateTime transactionDateTime,
			String transactionId, String status) {
		super();
		this.senderAccountNumber = senderAccountNumber;
		this.receiverAccountNumber = receiverAccountNumber;
		this.transactionDateTime = transactionDateTime;
		this.transactionId = transactionId;
		this.status = status;
	}
	@Override
	public String toString() {
		return "TransactionResponse [senderAccountNumber=" + senderAccountNumber + ", receiverAccountNumber="
				+ receiverAccountNumber + ", transactionDateTime=" + transactionDateTime + ", transactionId="
				+ transactionId + ", status=" + status + "]";
	}
	public TransactionResponse() {
		super();
	}
    
}

