package com.rk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.rk.dto.Request;
import com.rk.dto.Response;
import com.rk.entity.Employee;
import com.rk.service.EmployeeService;

@RestController
@RequestMapping("/employee")
@CrossOrigin()
public class EmpController {
	@Autowired
	private EmployeeService service;
	@GetMapping("/")
	public String msg() {
		return "Hello Friends";
	}
	@RequestMapping(value="/add",method = RequestMethod.POST ,consumes ="application/json",produces="application/json")  
	//@PostMapping(value="/add")
	public ResponseEntity<Response> addEmployee(@RequestBody Request request){
		 Response response = service.addEmployee(request);
		 return new ResponseEntity<Response>(response,HttpStatus.CREATED);
	}

	@GetMapping("/list")
	public ResponseEntity<List<Employee>> list(){
		List<Employee> courses= service.getList();
		return new ResponseEntity<List<Employee>>(courses,HttpStatus.OK);
	 }
	@PutMapping("/update/{eid}")
	public ResponseEntity<Response> updateEmployee(@PathVariable int eid,@RequestBody Request request){
		Response response = service.updateEmployee(eid,request);
		return new ResponseEntity<Response>(response,HttpStatus.CREATED);
	}
	@DeleteMapping("/remove/{eid}")
	public ResponseEntity<String> removeEmployee(@PathVariable int eid){
		String status=service.removeEmployee(eid);
		return new ResponseEntity<String>(status,HttpStatus.CREATED);
	}
	
	@GetMapping("/count")
	public ResponseEntity<Long> getEmpCount(){
		return new ResponseEntity<Long>(service.getEmpCount(), HttpStatus.OK);
	}

}
