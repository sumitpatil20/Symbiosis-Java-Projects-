

package com.rk.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rk.entity.User;
import com.rk.service.UserService;

@RestController
@RequestMapping(value = "/user/api")
public class UserController {

	@Autowired
	private UserService service;
	
	@CrossOrigin
	@PostMapping("/register")
	public ResponseEntity<User> addUser(@RequestBody User user) {
		return new ResponseEntity<User>(service.addUser(user), HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<User> loginUser(@RequestBody User userRequest) {
		return new ResponseEntity<User>(service.loginUser(userRequest), HttpStatus.OK);
	}
	
	@GetMapping("/list")
	public ResponseEntity<List<User>> getlist() {
		return new ResponseEntity<List<User>>(service.getList(), HttpStatus.ACCEPTED);
	}
	
	@CrossOrigin
	@DeleteMapping("/delete/{uid}")
	public ResponseEntity<String> delete(@PathVariable int uid) {
		return new ResponseEntity<String>(service.delete(uid), HttpStatus.OK);
	}
	

	@GetMapping("/get/{uid}")
	public ResponseEntity<User> getUserById(@PathVariable int uid) {
		return new ResponseEntity<User>(service.getUserById(uid), HttpStatus.CREATED);
	}
	
	@CrossOrigin
	@PutMapping("/update/{uid}")
	public ResponseEntity<User> update(@PathVariable int uid, @RequestBody User userRequest) {
		return new ResponseEntity<User>(service.update(uid, userRequest), HttpStatus.OK);
	}
	
}