package com.yk.mybank.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yk.mybank.user.model.dto.UserDTO;
import com.yk.mybank.user.model.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("user")
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService;
	
	@PostMapping("/login")
	public ResponseEntity<?> login(UserDTO userDTO) {
		
		userService.login(userDTO);
		
		return ResponseEntity.ok(null);
	}
	
}
