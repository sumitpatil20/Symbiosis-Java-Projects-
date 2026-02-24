package com.rk.entity;

import org.springframework.stereotype.Component;

@Component
public class PayDetails {
private String name;
private int receiverAccountNumber;
private float fees;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getReceiverAccountNumber() {
	return receiverAccountNumber;
}
public void setReceiverAccountNumber(int receiverAccountNumber) {
	this.receiverAccountNumber = receiverAccountNumber;
}
public float getFees() {
	return fees;
}
public void setFees(float fees) {
	this.fees = fees;
}
@Override
public String toString() {
	return "PayDetails [name=" + name + ", receiverAccountNumber=" + receiverAccountNumber + ", fees=" + fees + "]";
}


}
