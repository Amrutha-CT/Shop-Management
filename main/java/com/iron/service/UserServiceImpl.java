package com.iron.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.iron.entity.User;
import com.iron.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;

	@Override
	@Transactional
	public boolean updatePassword(String username, String oldPassword, String newPassword) {
		User user = userRepository.findByUsernameAndPassword(username, oldPassword);
		if (user != null) {
			user.setPassword(newPassword);
			userRepository.saveAndFlush(user);
			return true;
		}
		return false;
	}
}