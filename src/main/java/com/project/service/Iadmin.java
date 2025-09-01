package com.project.service;

import java.util.List;

import com.project.dto.Admindto;
import com.project.entity.Admin;

public interface Iadmin {

	public Admin checkAdmin(Admindto admin,Integer oId);
	
	public List<Admin> findByOrgId(Integer oId);
	
}
