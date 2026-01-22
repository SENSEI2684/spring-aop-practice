package com.turing.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turing.jpa.model.entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	 User findByUsername(String username);
}
