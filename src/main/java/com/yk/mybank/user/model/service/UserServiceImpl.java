package com.yk.mybank.user.model.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.yk.mybank.user.model.dto.UserDTO;

@Service
public class UserServiceImpl implements UserService {

	@Override
	public ResponseEntity<?> login(UserDTO userDTO) {
			
		return ResponseEntity.ok(null);
	}
}
