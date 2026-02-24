package com.sbi.dto;

import org.springframework.stereotype.Component;

@Component
public class TransferAccount {
	private int senderAccountNumber;
	private int receiverAccountNumber;
	private String name;
	private double fees;
	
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
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getFees() {
		return fees;
	}
	public void setFees(double fees) {
		this.fees = fees;
	}
	public TransferAccount(int senderAccountNumber, int receiverAccountNumber, String name, double fees) {
		super();
		this.senderAccountNumber = senderAccountNumber;
		this.receiverAccountNumber = receiverAccountNumber;
		this.name = name;
		this.fees = fees;
	}
	@Override
	public String toString() {
		return "TransferAccount [senderAccountNumber=" + senderAccountNumber + ", receiverAccountNumber="
				+ receiverAccountNumber + ", name=" + name + ", fees=" + fees + "]";
	}
	public TransferAccount() {
		super();
	}

}
