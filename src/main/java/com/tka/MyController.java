package com.tka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MyController {

	@Autowired
	StudentService studentService;
	
	@GetMapping("/")
	public String getIndexPage() {
		System.err.println("index page display in browser...");
		return "index.html";
	}
	
	@GetMapping("/login-page")
	public String getLoginPage() {
		System.err.println("Login page display in browser...");
		return "login.html";
	}
	
	@PostMapping("/verify-page")
	public String checkLogin(String email,String password) {
		System.err.println("User-Name:- "+email);
		System.err.println("Password:- "+password);
		return "home.html";
	}
	
	@GetMapping("/register-page")
	public String registerPage() {
		System.err.println("Register page display in browser...");
		return "register.html";
	}
	
	@PostMapping("/add-student")
	public String addUser(@ModelAttribute Student student) {
		System.err.println("Student :- "+student);
		boolean isAdded = studentService.addStudent(student);
		if(isAdded)
			return "home.html";
		return "register.html";
	}
}
