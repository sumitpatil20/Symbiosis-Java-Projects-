package com.rk.dto;

import org.springframework.stereotype.Component;

@Component
public class Request {
	//
	private String name;
	private String address;
	private long mobile;
	private int cid;
	private float courseFee;
	private String CourseName;
	
	
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public float getCourseFee() {
		return courseFee;
	}
	public void setCourseFee(float courseFee) {
		this.courseFee = courseFee;
	}
	public String getCourseName() {
		return CourseName;
	}
	public void setCourseName(String courseName) {
		CourseName = courseName;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public long getMobile() {
		return mobile;
	}
	public void setMobile(long mobile) {
		this.mobile = mobile;
	}
	@Override
	public String toString() {
		return "Request [name=" + name + ", address=" + address + ", mobile=" + mobile + ", cid=" + cid + ", courseFee="
				+ courseFee + ", CourseName=" + CourseName + "]";
	}
	
	
    
}
