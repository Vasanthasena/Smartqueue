package com.project.dto;

public class Organizationdto {

	private String name;
	private String pass;
	public void setName(String name) {
		this.name = name;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	public String getName() {
		return name;
	}
	public String getPass() {
		return pass;
	}
	@Override
	public String toString() {
		return "Organizationdto [name=" + name + ", pass=" + pass + "]";
	}
	public Organizationdto(String name, String pass) {
		super();
		this.name = name;
		this.pass = pass;
	}
	public Organizationdto() {
		// TODO Auto-generated constructor stub
	}
	
	
}
