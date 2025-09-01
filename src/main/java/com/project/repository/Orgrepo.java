package com.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.entity.Organization;

public interface Orgrepo extends JpaRepository<Organization,Integer> {
Optional<Organization> findByOrgName(String name);

}
