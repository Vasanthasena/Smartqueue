package com.project.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Admindto {
	@JsonProperty("aCode")
private String aCode;
	@JsonProperty("aPass")
private String aPass;
public String getaCode() {
	return aCode;
}
public void setaCode(String aCode) {
	this.aCode = aCode;
}
public String getaPass() {
	return aPass;
}
public void setaPass(String aPass) {
	this.aPass = aPass;
}
@Override
public String toString() {
	return "Admindto [aCode=" + aCode + ", aPass=" + aPass + "]";
}





}
