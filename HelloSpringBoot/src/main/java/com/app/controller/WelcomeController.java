package com.app.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.app.component.Employee;

@RestController              // combination of controller and ResponseBody , to handle third party API
//@Controller                  // ResponseBody is mandatory to write , all is in one browser or monolithic application
public class WelcomeController {
	
@GetMapping("/")              //URI- is between ("/") also called as endpoint
//@ResponseBody
public String msg() {
	return "Hello Friends...!";
}

@GetMapping("/vote")         
public String checkForVote(@RequestParam String name , @RequestParam int age) {
	if(age>= 18) 
		return "<h1><font color='green'> Congrats you are eligible for voting (mr/mrs/miss)"+name+"</font>";
	else 
		return "<h1><font color='green'> Soory you are not eligible for voting (mr/mrs/miss)"+name+"</font>";

}
@GetMapping("emp/{id}")
public Employee getEmployee(@PathVariable int id) {
	if(id==101) {
		Employee emp = new Employee();
		emp.setEmpId(101);
		emp.setEmpName("Sumit");
		emp.setEmpSal(20000);
		return emp;
	}
	else
		return null;
}
@PostMapping("/addemp")
public ResponseEntity<Employee> addEmp(@RequestBody Employee employee){
	return new ResponseEntity<Employee>(employee,HttpStatus.CREATED);
}

}
