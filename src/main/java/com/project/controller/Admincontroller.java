package com.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.Admindto;
import com.project.entity.Admin;
import com.project.repository.Adminrepo;
import com.project.service.AdminServiceImpl;

@RestController
@CrossOrigin("*")
public class Admincontroller {

	@Autowired
	private AdminServiceImpl service;
	
	@Autowired
	private Adminrepo adminRepository;
	
	@PutMapping("/login/admin/{oId}")
	public Admin checkAdmin(@RequestBody  Admindto ad,@PathVariable Integer oId) {
		
		return service.checkAdmin(ad, oId);
	}
	@GetMapping("/admin/{acode}")
	public ResponseEntity<Admin> getAdminByAcode(@PathVariable String acode) {
	    return adminRepository.findByACode(acode)
	        .map(ResponseEntity::ok)
	        .orElse(ResponseEntity.notFound().build());
	}
	@GetMapping("/getall/admin/{oId}")
	public List<Admin> getAdminByOrgId(@PathVariable  Integer oId){
		return service.findByOrgId(oId);
	}

}
