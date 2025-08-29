package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/client2")
public class Client2Controller {
	
	@Autowired
	RestTemplate restTemplate;
	
	@GetMapping("/get")
	public String Msg() {
		String msg = restTemplate.getForObject("http://localhost:8081/client1/get", String.class);
		return "Client 1 Message is :"+msg;
	}

}
