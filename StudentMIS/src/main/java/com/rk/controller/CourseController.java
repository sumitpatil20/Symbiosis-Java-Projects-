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
import com.rk.entity.Course;
import com.rk.service.CourseService;

@RestController
@RequestMapping("/course")
public class CourseController {
@Autowired
private CourseService service;
@GetMapping("/")
public String msg() {
	return "Hello Friends";
}
@RequestMapping(value="/add",method = RequestMethod.POST ,consumes ="application/json",produces="application/json")  
//@PostMapping(value="/add")
public ResponseEntity<Response> addCourse(@RequestBody Request request){
	 Response response = service.addCourse(request);
	 return new ResponseEntity<Response>(response,HttpStatus.CREATED);
}

@PostMapping("/addAll")
public ResponseEntity<List<Course>> addCourses(@RequestBody List<Request> requests) {
   List<Course> response = service.addCourses(requests);
   return new ResponseEntity<>(response, HttpStatus.CREATED);
}

@GetMapping("/list")
public ResponseEntity<List<Course>> list(){
	List<Course> courses= service.getList();
	return new ResponseEntity<List<Course>>(courses,HttpStatus.OK);
 }
@PutMapping("/update/{cid}")
public ResponseEntity<Response> update(@PathVariable int cid,@RequestBody Request request){
	Response response = service.update(cid,request);
	return new ResponseEntity<Response>(response,HttpStatus.CREATED);
}
@DeleteMapping("/remove/{cid}")
public ResponseEntity<String> remove(@PathVariable int cid){
	String status=service.remove(cid);
	return new ResponseEntity<String>(status,HttpStatus.CREATED);
}
}
