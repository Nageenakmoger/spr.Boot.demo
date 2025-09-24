package com.example.spr.Boot.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
	
	@GetMapping("/greet")
	public String greet() {
		System.out.println("Request received by controller");
		return "Good day!";
	}
	
	@GetMapping("/handleData")
	public String handleData(String data) {
		System.out.println("data received with req: " + data);
		return "Response - " + data;
	}
	
	@PostMapping("/handleObject")
	public  String handleObject(@RequestBody Student st) {
		System.out.println("Object received: " + st);
		return "response: " + st.name;
	}
}
