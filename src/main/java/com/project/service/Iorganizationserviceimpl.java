package com.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.Organizationdto;
import com.project.entity.Organization;
import com.project.entity.Services;
import com.project.repository.Orgrepo;

@Service
public class Iorganizationserviceimpl implements Iorganizationservice {
	
	@Autowired
	private Orgrepo repo1;

	@Override
	public Organization checkOrganization(Organizationdto dto) {
		//String ans="";
		Optional<Organization> op1 = repo1.findByOrgName(dto.getName());
		
		if(op1.isEmpty()) {
			return op1.orElseThrow(()-> new RuntimeException("No Organizations is Found for Given ID"));
		}
		Organization org = op1.get();
		String pass=dto.getPass();
		
		if(!pass.equalsIgnoreCase(org.getPassWord())){
			//ans="Yes";
			return op1.orElseThrow(()->new RuntimeException("PassWord is Incorrect"));
		}
		
		return org;
	}

	@Override
	public List<Services> getServicesByOrgId() {
		return null;
	}

	@Override
	public List<Organization> getAllOrg() {
		return repo1.findAll();
	}
	
	
	
	

}
