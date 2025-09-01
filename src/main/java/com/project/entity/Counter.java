package com.project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;

@Entity
public class Counter {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer cId;
	@Column(nullable = false)
	@NotNull
	private String cName;
	@ManyToOne
	@JoinColumn(name="orgId")
	private Organization org;
	@ManyToOne
	@JoinColumn(name="sId")
	private Services service;
	
	public Counter() {
		super();
	}
	
	public Counter(String cName, Organization org, Services service) {
		super();
		this.cName = cName;
		this.org = org;
		this.service = service;
	}
	
	
	public Integer getcId() {
		return cId;
	}

	public void setcId(Integer cId) {
		this.cId = cId;
	}

	public void setcName(String cName) {
		this.cName = cName;
	}
	public void setOrg(Organization org) {
		this.org = org;
	}
	public void setService(Services service) {
		this.service = service;
	}
	public String getcName() {
		return cName;
	}
	public Organization getOrg() {
		return org;
	}
	public Services getService() {
		return service;
	}
	@Override
	public String toString() {
		return "Counter [cId=" + cId + ", cName=" + cName + ", org=" + org + ", service=" + service + "]";
	}
	
	
	
}
