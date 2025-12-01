package com.example.Student_Management_System.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	@GetMapping("/")
	public String homepage()
	{
		return "index";
	}
	
	@GetMapping("/studRegistration")
	public String studRegistration()
	{
		return "studRegistration";
	}
	
	@GetMapping("/teacherRegistration")
	public String teacherRegistration()
	{
		return "teacherRegistration";
	}

}
