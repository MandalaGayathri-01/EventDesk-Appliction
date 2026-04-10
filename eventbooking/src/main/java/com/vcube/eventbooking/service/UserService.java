package com.vcube.eventbooking.service;

import org.springframework.stereotype.Service;

import com.vcube.eventbooking.model.User;

@Service
public interface UserService {
	User saveUser(User user);

	User getUserById(Long id);

	User findByEmail(String email);
	User registerUser(User user);
}
