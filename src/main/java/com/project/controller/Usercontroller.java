package com.project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.Logindto;
import com.project.entity.Users;
import com.project.service.IuserserviceImpl;

@RestController
@CrossOrigin("*")
public class Usercontroller {

	@Autowired
	IuserserviceImpl service;
	public Usercontroller() {
		
	}
	
	@PostMapping("/signup")
	@CrossOrigin("*")
	public Users addUser(@RequestBody Users user) {
		return service.addUser(user);
	}
	@PostMapping("/login")
	@CrossOrigin("*")
	public Users checkUser(@RequestBody Logindto dto) {
		System.out.println(dto.getName());
		System.out.println(dto.getPass());
		return service.checkUser(dto);
	}
}
