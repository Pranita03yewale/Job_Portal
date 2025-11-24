package com.jobportal.Job.Portal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.Job.Portal.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{
	User findByEmail(String email);
}
