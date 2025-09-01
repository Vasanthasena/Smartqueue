package com.project.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Counterdto {

	@JsonProperty("cName")
	private String cName;
	@JsonProperty("oId")
	private Integer oId;
	@JsonProperty("sId")
	private Integer sId;
	
	public Integer getoId() {
		return oId;
	}
	public void setoId(Integer oId) {
		this.oId = oId;
	}
	public Integer getsId() {
		return sId;
	}
	public void setsId(Integer sId) {
		this.sId = sId;
	}
	
	public String getcName() {
		return cName;
	}
	public void setcName(String cName) {
		this.cName = cName;
	}
	public Counterdto(String cId, Integer oId, Integer sId) {
		super();
		this.cName = cId;
		this.oId = oId;
		this.sId = sId;
	}
	public Counterdto() {
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Counterdto [cId=" + cName + ", oId=" + oId + ", sId=" + sId + "]";
	}
	
	
	
}
