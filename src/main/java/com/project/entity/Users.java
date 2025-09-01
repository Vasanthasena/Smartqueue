package com.project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="Users")
public class Users {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer Uid;
	@NotNull
	private String Uname;
	@NotEmpty
	private String Upass;
	@Column(unique=true)
	private String uMail;
	public void setUname(String uname) {
		Uname = uname;
	}
	public void setUpass(String upass) {
		Upass = upass;
	}
	public Users() {
		
	}
	
	public String getUname() {
		return Uname;
	}
	public String getUpass() {
		return Upass;
	}

	
	

	public Integer getUid() {
		return Uid;
	}
	public String getuMail() {
		return uMail;
	}
	public void setuMail(String uMail) {
		this.uMail = uMail;
	}
	@Override
	public String toString() {
		return "Users [Uid=" + Uid + ", Uname=" + Uname + ", Upass=" + Upass + ", Umail=" + uMail + "]";
	}
	
	
	
	
	
}
