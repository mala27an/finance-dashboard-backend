package com.jsp.finance.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.finance.dao.UserDao;
import com.jsp.finance.entity.User;
import com.jsp.finance.exception.IdNotFoundException;
import com.jsp.finance.responsestructure.ResponseStructure;

import jakarta.validation.Valid;

@Service
public class UserService {

	@Autowired
	private UserDao userDao;

	public ResponseEntity<?> saveUser(User user) {
		User savedUser = userDao.saveUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(ResponseStructure.builder()
				.status(HttpStatus.CREATED.value()).message("User saved successfully").body(savedUser).build());
	}

	public ResponseEntity<?> getAllUser() {
		List<User> users = userDao.getAllUser();
		return ResponseEntity.status(HttpStatus.FOUND).body(ResponseStructure.builder().status(HttpStatus.FOUND.value())
				.message("Users Fount Successfully").body(users).build());
	}

	public ResponseEntity<?> getUserById(int id) {

		Optional<User> optional = userDao.getUserById(id);

		if (optional.isPresent()) {

			return ResponseEntity.status(HttpStatus.FOUND).body(ResponseStructure.builder()
					.status(HttpStatus.FOUND.value()).message("User Fount Successfully by ID").body(optional).build());
		} else {
			throw new IdNotFoundException("User Id is Not Found");
		}

	}

	public ResponseEntity<?> updateUser(int id, @Valid User user) {

		Optional<User> optional = userDao.getUserById(id);

		if (optional.isPresent()) {
			User existingUser = optional.get();

			existingUser.setName(user.getName());
			existingUser.setEmail(user.getEmail());
			existingUser.setRole(user.getRole());
			existingUser.setActive(user.isActive());

			User updateUser = userDao.saveUser(existingUser);

			return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
					.message("User updated successfully").body(updateUser).build());
		} else {
			throw new IdNotFoundException("ID is not found");
		}

	}

	public ResponseEntity<?> updateUserStatus(int id, boolean active) {

		Optional<User> optional = userDao.getUserById(id);
		if (optional.isPresent()) {

			User user = optional.get();
			user.setActive(active);

			User updatedUser = userDao.saveUser(user);

			return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
					.message("User Status Updated successfully").body(updatedUser).build());
		} else {
			throw new IdNotFoundException("User ID not found for status update");
		}
	}

	public ResponseEntity<?> deleteUser(int id) {
		Optional<User> optional = userDao.getUserById(id);

		if (optional.isPresent()) {
			userDao.deleteUser(id);

			return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
					.message("User deleted successfully").body(optional).build());
		} else {
			throw new IdNotFoundException("User id not found for delete");
		}
	}
}
