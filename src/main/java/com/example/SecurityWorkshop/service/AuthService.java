package com.example.SecurityWorkshop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.SecurityWorkshop.dto.LoginDTO;
import com.example.SecurityWorkshop.dto.RegisterDTO;
import com.example.SecurityWorkshop.entity.Users;
import com.example.SecurityWorkshop.repository.UserRepository;

@Service
public class AuthService {

	@Autowired
	UserRepository repo;
	@Autowired
	private PasswordEncoder passwordEncoder;
    @Autowired
	private AuthenticationManager authenticationManager;
	
	public String register(RegisterDTO input) {
		Users user = new Users();
		user.setName(input.getName());
		user.setEmail(input.getEmail());
		user.setPassword(passwordEncoder.encode(input.getPassword()));
		user.setRole(input.getRole());
		
		repo.save(user);
		return "User Added Successfully";
	}
	
	public Users login(LoginDTO input) {
		Users user = repo.findByEmail(input.getEmail());

		if (user != null && passwordEncoder.matches(input.getPassword(), user.getPassword())) {
			authenticationManager
					.authenticate(new UsernamePasswordAuthenticationToken(
							input.getEmail(), input.getPassword()));
			return user;
		}
		return null;
	}
}
