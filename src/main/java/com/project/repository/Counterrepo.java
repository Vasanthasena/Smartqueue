package com.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.entity.Counter;

public interface Counterrepo extends JpaRepository<Counter,Integer>{
	
	List<Counter> findByOrg_OrgId(Integer orgId);

List<Counter> findByService_SId(Integer sId);

List<Counter> findByService_SName(String name);

long deleteByCName(String cName);


}

