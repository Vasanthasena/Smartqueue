package com.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.Servicedto;
import com.project.entity.Services;
import com.project.service.ServiceImpl;

@RestController
@RequestMapping("/services")
@CrossOrigin("*")
public class ServiceController {

	@Autowired
	private ServiceImpl service;
	
	@PostMapping("/add")
	public Services add(@RequestBody Servicedto dto) {
		return service.addService(dto);
	}
	
	@GetMapping("/getbyid/{sId}")
	public Services getByServiceId(@PathVariable  Integer sId) {
		return service.getByServiceId(sId);
	}
	@GetMapping("/getbyorgid/{oId}")
	public List<Services> getAllByOrgId(@PathVariable Integer oId){
		return service.getAllServicesByOrgId(oId);
	}
	@PutMapping("/update/{sId}")
	public Services updateService(@PathVariable Integer sId,@RequestBody Servicedto dto) {
		return service.updateServices(sId, dto);
	}
	@DeleteMapping("/delete/{sId}")
	public String deleteService(@PathVariable Integer sId) {
		return service.deleteServices(sId);
	}
	@DeleteMapping("/delete/name/{sName}")
	public long deleteService(@PathVariable String sName) {
		return service.deleteServiceByName(sName);
	}
	
	
}
