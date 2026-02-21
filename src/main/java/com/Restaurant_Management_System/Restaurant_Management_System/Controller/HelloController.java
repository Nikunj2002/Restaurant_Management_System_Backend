package com.Restaurant_Management_System.Restaurant_Management_System.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	@GetMapping("/Hello")
	public String sayHello() {
		return "Hello";
	}
}
