package com.rk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import com.rk.entity.Student;
import com.rk.service.StudentService;


@RestController
@RequestMapping("/student")          //base
public class StudentController {
	@Autowired
	private StudentService service;
@GetMapping("/")
public String msg() {
	return "Hello Friends";
}
 @RequestMapping(value="/add",method = RequestMethod.POST ,consumes ="application/json",produces="application/json")  
 //@PostMapping(value="/add")
 public ResponseEntity<Response> addStudent(@RequestBody Request request){
	 Response response = service.addStudent(request);
	 return new ResponseEntity<Response>(response,HttpStatus.CREATED);
 }
@GetMapping("/list")
public ResponseEntity<List<Student>> list(){
	List<Student> students= service.getList();
	return new ResponseEntity<List<Student>>(students,HttpStatus.OK);
 }
@PutMapping("/update/{sid}")
public ResponseEntity<Response> update(@PathVariable int sid,@RequestBody Request request){
	Response response = service.update(sid,request);
	return new ResponseEntity<Response>(response,HttpStatus.CREATED);
}
@DeleteMapping("/remove/{sid}")
public ResponseEntity<String> remove(@PathVariable int sid){
	String status=service.remove(sid);
	return new ResponseEntity<String>(status,HttpStatus.CREATED);
}
}
