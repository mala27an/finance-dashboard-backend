package com.jsp.finance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.finance.entity.User;
import com.jsp.finance.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/users")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping
	public ResponseEntity<?> saveUser(@Valid @RequestBody User user) {
		return userService.saveUser(user);
	}

	@GetMapping
	public ResponseEntity<?> getAllUsers() {
		return userService.getAllUser();
	}

	@GetMapping("{id}")
	public ResponseEntity<?> getUserById(@PathVariable int id) {
		return userService.getUserById(id);
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateUser(@PathVariable int id, @Valid @RequestBody User user) {
		return userService.updateUser(id, user);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteUser(@PathVariable int id) {
		return userService.deleteUser(id);
	}

	@PatchMapping("/{id}/status/{active}")
	public ResponseEntity<?> updateUserStatus(@PathVariable int id, @PathVariable boolean active) {

		return userService.updateUserStatus(id, active);
	}
}
