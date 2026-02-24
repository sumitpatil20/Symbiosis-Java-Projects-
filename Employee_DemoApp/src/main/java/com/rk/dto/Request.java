package com.rk.dto;

import java.util.Date;

import org.springframework.stereotype.Component;

@Component
public class Request {
	private int eid;
	private String empFirstName;
	private String empLastName;
	private String empEmail;
	private String empPhone;
	private Date empDob;
	private String empPassword;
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
	
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	@Override
	public String toString() {
		return "Request [eid=" + eid + ", empFirstName=" + empFirstName + ", empLastName=" + empLastName + ", empEmail="
				+ empEmail + ", empPhone=" + empPhone + ", empDob=" + empDob + ", empPassword=" + empPassword + "]";
	}
	
	

}
