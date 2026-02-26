package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;

public class cescontroller {
	@GetMapping("/home")
	public String rocks() {
		return "Welcome to adityaCse";
	}
	
	@GetMapping("/adityait")
	public String rocks1() {
		return "Welcome to adityait";
	}

}
