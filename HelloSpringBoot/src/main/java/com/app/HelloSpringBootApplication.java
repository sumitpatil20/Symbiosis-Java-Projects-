package com.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
//@RestController
public class HelloSpringBootApplication {

	public static void main(String[] args) {
		SpringApplication.run(HelloSpringBootApplication.class, args);
		System.out.println("Hello Friends");
	}
//	@GetMapping("/")
//	public String welcome(@RequestParam String name, @RequestParam String college) {
//		return "<h1><font color='green'> Hello Friends : "+name+":"+college;
//	}

}
