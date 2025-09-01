package com.project.dto;

public class Logindto {

	private String name;
	private String pass;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	public Logindto(String name, String pass) {
		super();
		this.name = name;
		this.pass = pass;
	}
	public Logindto() {
		// TODO Auto-generated constructor stub
	}
	
}
