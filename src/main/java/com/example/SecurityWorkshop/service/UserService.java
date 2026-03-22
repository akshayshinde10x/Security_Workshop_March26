package com.example.SecurityWorkshop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SecurityWorkshop.entity.Users;
import com.example.SecurityWorkshop.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository repo;
	
	public List<Users> getAllUsers(){
		return repo.findAll();
	}
}
