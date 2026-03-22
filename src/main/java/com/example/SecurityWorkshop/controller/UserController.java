package com.example.SecurityWorkshop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SecurityWorkshop.entity.Users;
import com.example.SecurityWorkshop.service.UserService;

@RestController
public class UserController {

	@Autowired
	private UserService service;
	
	@GetMapping("/index")
	public String index() {
		return "Welcome to Index Page";
	}
	
	@GetMapping("/home")
	public String home() {
		return "Welcome to Home Page";
	}
	
	@GetMapping("/users")  //RBAC
	@PreAuthorize("hasRole('ADMIN')")
	public List<Users> getAllUsers() {
		return service.getAllUsers();
	}
	
}
