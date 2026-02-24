package com.rk.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column(name="eid")
private int eid;
private String empFirstName;
private String empLastName;
private String empEmail;
private String empPhone;
private Date empDob;
private String empPassword;
public int getEid() {
	return eid;
}
public void setEid(int eid) {
	this.eid = eid;
}
public String getEmpFirstName() {
	return empFirstName;
}
public void setEmpFirstName(String empFirstName) {
	this.empFirstName = empFirstName;
}
public String getEmpLastName() {
	return empLastName;
}
public void setEmpLastName(String empLastName) {
	this.empLastName = empLastName;
}
public String getEmpEmail() {
	return empEmail;
}
public void setEmpEmail(String empEmail) {
	this.empEmail = empEmail;
}
public String getEmpPhone() {
	return empPhone;
}
public void setEmpPhone(String empPhone) {
	this.empPhone = empPhone;
}

public Date getEmpDob() {
	return empDob;
}
public void setEmpDob(Date empDob) {
	this.empDob = empDob;
}
public String getEmpPassword() {
	return empPassword;
}
public void setEmpPassword(String empPassword) {
	this.empPassword = empPassword;
}
@Override
public String toString() {
	return "Employee [eid=" + eid + ", empFirstName=" + empFirstName + ", empLastName=" + empLastName + ", empEmail="
			+ empEmail + ", empPhone=" + empPhone + ", empDob=" + empDob + ", empPassword=" + empPassword + "]";
}
public Employee(int eid, String empFirstName, String empLastName, String empEmail, String empPhone, Date empDob,
		String empPassword) {
	super();
	this.eid = eid;
	this.empFirstName = empFirstName;
	this.empLastName = empLastName;
	this.empEmail = empEmail;
	this.empPhone = empPhone;
	this.empDob = empDob;
	this.empPassword = empPassword;
}
public Employee() {
	super();
	// TODO Auto-generated constructor stub
}

}
