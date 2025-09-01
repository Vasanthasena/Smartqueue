package com.project.entity;

import com.project.enums.Orgtype;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

@Entity
public class Organization {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer orgId;
	@Column(nullable = false)
	@NotNull
	private String orgName;
	@Enumerated(EnumType.STRING)
	private Orgtype orgType;
	@Column(nullable = false)
	@NotNull
	private String passWord;
	
	public Organization() {
		
	}
	
	public Integer getOrgId() {
		return orgId;
	}
	
	

	public void setOrgId(Integer orgId) {
		this.orgId = orgId;
	}

	public String getPassWord() {
		return this.passWord;
	}
	public void setPassWord(String passWord) {
		this.passWord = passWord;
	}
	public String getOrgName() {
		return orgName;
	}
	public Orgtype getOrgType() {
		return orgType;
	}
	public Organization(String orgName, Orgtype orgType) {
		super();
		this.orgName = orgName;
		this.orgType = orgType;
	}
	@Override
	public String toString() {
		return "Organization [orgId=" + orgId + ", orgName=" + orgName + ", orgType=" + orgType + "]";
	}
	public void setOrgName(String orgName) {
		this.orgName = orgName;
	}
	public void setOrgType(Orgtype orgType) {
		this.orgType = orgType;
	}
	
	
	
}
