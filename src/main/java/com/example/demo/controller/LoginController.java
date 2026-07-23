package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.LoginRequestDTO;
import com.example.demo.dto.LoginResponseDTO;
import com.example.demo.service.JWTService;

@RestController
@RequestMapping("/auth")
public class LoginController {
	@Autowired
	JWTService jwtService;

	@GetMapping("/headers")
	public String getHeaders(@RequestBody LoginRequestDTO ssoparams) {
		return "abc";
	}

	@PostMapping("/login")
	public LoginResponseDTO login(@RequestBody LoginRequestDTO ssoParams) {
		if (ssoParams.getUsername().equalsIgnoreCase("admin") && ssoParams.getPassword().equalsIgnoreCase("admin123")) {
			return new LoginResponseDTO(jwtService.generateToken(ssoParams.getUsername()));
		}
		throw new RuntimeException("Invalid Credentials");
	}
}
