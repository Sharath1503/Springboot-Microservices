package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/client2")
public class Client2Controller {
	
	@GetMapping("/get")
	public String Msg()
	{
		return "Hello from Client 2";
	}

}
