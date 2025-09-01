package com.project.service;

	

import java.util.List;

import com.project.dto.Organizationdto;
import com.project.entity.Organization;
import com.project.entity.Services;


public interface Iorganizationservice {

	public Organization checkOrganization(Organizationdto dto);
	public List<Services> getServicesByOrgId();
	public List<Organization> getAllOrg();
}

