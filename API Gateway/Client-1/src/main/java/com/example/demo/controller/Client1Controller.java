package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/client")
public class Client1Controller {
	
	@GetMapping("/get")
	public String getMethod()
	{
		return "Hello Welcome to API Gateway";
	}
	
	

}
