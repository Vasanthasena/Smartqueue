package com.project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Services {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer sId;
	@Column(nullable = false)
	private String sName;
	@ManyToOne
	@JoinColumn(name="orgId",nullable = false)
	private Organization org;
	
	
	public Integer getsId() {
		return sId;
	}



	public String getsName() {
		return sName;
	}

	public void setsName(String sName) {
		this.sName = sName;
	}
	
	
	public Organization getOrg() {
		return org;
	}



	public void setOrg(Organization org) {
		this.org = org;
	}



	public Services() {
		super();
	}
	
	
	
	

}
