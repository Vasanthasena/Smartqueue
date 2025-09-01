package com.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.entity.Users;

public interface Usersrepo extends JpaRepository<Users, Integer> {

	Optional<Users> findByUMail(String umail);

	
}
