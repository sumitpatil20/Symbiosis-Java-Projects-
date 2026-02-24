package com.app;

public class Employee {
private int empId;
private String empName;
private String empGender;
private int empSalary;
private int empYearOfJoining;
private String empDept;
private int empAge;
public int getEmpId() {
	return empId;
}
public void setEmpId(int empId) {
	this.empId = empId;
}
public String getEmpName() {
	return empName;
}
public void setEmpName(String empName) {
	this.empName = empName;
}
public String getEmpGender() {
	return empGender;
}
public void setEmpGender(String empGender) {
	this.empGender = empGender;
}
public int getEmpSalary() {
	return empSalary;
}
public void setEmpSalary(int empSalary) {
	this.empSalary = empSalary;
}
public int getEmpYearOfJoining() {
	return empYearOfJoining;
}
public void setEmpYearOfJoining(int empYearOfJoining) {
	this.empYearOfJoining = empYearOfJoining;
}
public String getEmpDept() {
	return empDept;
}
public void setEmpDept(String empDept) {
	this.empDept = empDept;
}
public int getEmpAge() {
	return empAge;
}
public void setEmpAge(int empAge) {
	this.empAge = empAge;
}
public Employee(int empId, String empName, String empGender, int empSalary, int empYearOfJoining, String empDept,
		int empAge) {
	super();
	this.empId = empId;
	this.empName = empName;
	this.empGender = empGender;
	this.empSalary = empSalary;
	this.empYearOfJoining = empYearOfJoining;
	this.empDept = empDept;
	this.empAge = empAge;
}
@Override
public String toString() {
	return "Employee [empId=" + empId + ", empName=" + empName + ", empGender=" + empGender + ", empSalary=" + empSalary
			+ ", empYearOfJoining=" + empYearOfJoining + ", empDept=" + empDept + ", empAge=" + empAge + "]";
}

}
