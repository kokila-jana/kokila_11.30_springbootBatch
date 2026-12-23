package com.example.morning;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class First
{
	@GetMapping("/h")
	String demo()
	{
		return "<h1>Hello kokila</h1>";
	}
	
	@GetMapping("/g")
	void fun()
	{
		System.out.println("Hello");
	}

}
