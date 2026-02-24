package com.app.beans;

import java.beans.ConstructorProperties;

public class Student {
private int sno;
private String sname;
private float savg;

@ConstructorProperties(value= {"no","name","avg"})
public Student(int sno, String sname, float savg) {
	System.out.println("Student : 3 - param Constructor");
	this.sno = sno;
	this.sname = sname;
	this.savg = savg;
}

@Override
public String toString() {
	return "Student [sno=" + sno + ", sname=" + sname + ", savg=" + savg + "]";
}

}
