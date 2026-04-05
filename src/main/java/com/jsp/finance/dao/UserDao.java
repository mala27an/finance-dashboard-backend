package com.jsp.finance.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.finance.entity.User;
import com.jsp.finance.repository.UserRepository;

@Repository
public class UserDao {

	@Autowired
	private UserRepository userRepository;

	public User saveUser(User user) {

		return userRepository.save(user);
	}

	public List<User> getAllUser() {

		return userRepository.findAll();
	}

	public Optional<User> getUserById(int id) {

		return userRepository.findById(id);
	}

	public void deleteUser(int id) {

		userRepository.deleteById(id);
	}

//	public Object updateUser(int id, @Valid User user) {
//		// TODO Auto-generated method stub
//		return userRepository.updateUser(id, user);
//	}

}
