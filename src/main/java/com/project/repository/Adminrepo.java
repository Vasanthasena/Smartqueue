package com.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.project.entity.Admin;

public interface Adminrepo extends JpaRepository<Admin,Integer>{
	@Query("SELECT a FROM Admin a WHERE a.ACode = :acode")
	Optional<Admin> findByACode(@Param("acode") String acode);
	
	List<Admin> findByOrg_OrgId(Integer OrgId);


}
