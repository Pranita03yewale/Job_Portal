package com.jobportal.Job.Portal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobportal.Job.Portal.entity.User;
import com.jobportal.Job.Portal.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;

	public void setUserRepository(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public User saveUser(User user) {
		return userRepository.save(user);
	}
	
	public boolean emailExists(String email) {
	    return userRepository.findByEmail(email) != null;
	}
	
	 // Validate user credentials for login
    public boolean validateUser(String email, String password) {
        User user = userRepository.findByEmail(email); // Find user by email
        if (user != null && user.getPassword().equals(password)) {
            return true; // Credentials are valid
        }
        return false; // Invalid credentials
    }

	
}
