package com.tcs.JwtService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.JwtService.entity.UserMaster;
import com.tcs.JwtService.service.UserMasterService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private UserMasterService userMasterService;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@PostMapping("/register")
	public ResponseEntity<?> registerUser(@RequestBody UserMaster userMaster) {
		userMaster.setPassword(passwordEncoder.encode(userMaster.getPassword()));
		userMasterService.save(userMaster);
		return ResponseEntity.status(HttpStatus.CREATED).body("User Created Successfully");
	}

}