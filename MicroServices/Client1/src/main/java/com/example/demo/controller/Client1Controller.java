package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/client1")
public class Client1Controller {
	
	@GetMapping("/get")
	public String Msg() {
		
		return "Hello from Client 1";
	}

}
