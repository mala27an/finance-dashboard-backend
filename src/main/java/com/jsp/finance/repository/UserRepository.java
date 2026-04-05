package com.jsp.finance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.finance.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

//	Object updateUser(int id, @Valid User user);

}
