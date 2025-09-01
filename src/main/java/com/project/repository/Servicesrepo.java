package com.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.entity.Services;

public interface Servicesrepo extends JpaRepository<Services, Integer> {

	List<Services> findByOrg_OrgId(Integer oId);
	long deleteBySName(String sName);
	
	
}
