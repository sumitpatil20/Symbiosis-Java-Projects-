package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.Employee;

@RestController
public class EmployeeController {

	@Autowired
	private Employee emp;
	
	@GetMapping("/employee")
	public Employee getEmployee() {
		emp.setEmpId(101);
		emp.setEmpName("Priyant");
		emp.setEmpSal(10000);
		return emp;
	}
}
