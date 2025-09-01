package com.project.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Servicedto {

	@JsonProperty("sName")
	private String sName;
	@JsonProperty("oId")
	private Integer oId;
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
	}
	public Integer getoId() {
		return oId;
	}
	public void setoId(Integer oId) {
		this.oId = oId;
	}
	public Servicedto(String sName, Integer oId) {
		super();
		this.sName = sName;
		this.oId = oId;
	}
	public Servicedto() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Servicedto [sName=" + sName + ", oId=" + oId + "]";
	}
	
}
