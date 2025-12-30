package com.yk.mybank.user.model.service;

import org.springframework.http.ResponseEntity;

import com.yk.mybank.user.model.dto.UserDTO;

public interface UserService {
	
	public ResponseEntity<?> login(UserDTO userDTO);
	
}
