package com.supraja.contoller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class WelcomeController {
	
	@RequestMapping("/hello1")
	
	public String hello1() {
		return "Java application development";
	}
	@RequestMapping("/hello2")
	
	public String hello2() {
		return "Spring application development";
	}

}
