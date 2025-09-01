package com.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.Organizationdto;
import com.project.entity.Organization;
import com.project.service.Iorganizationserviceimpl;

@RestController
@CrossOrigin("*")

public class OrganizationController {
	@Autowired
	Iorganizationserviceimpl service;

	@PostMapping("/login/org")
	public ResponseEntity<?> loginOrg(@RequestBody Organizationdto loginRequest) {
	    Organization org = service.checkOrganization(loginRequest);
	    if (org != null) {
	        return ResponseEntity.ok(org); 
	    } else {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	    }
	}
	
	@GetMapping("/getAll")
	public List<Organization> getAllOrg(){
		return service.getAllOrg();
	}
	
	
	
}
