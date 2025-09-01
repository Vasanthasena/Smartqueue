package com.project.entity;




import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name="Admin1")
public class Admin {
	
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     @NotNull
	 private Integer aId;
     
	
     @Column(name = "acode", nullable = false)
     @NotEmpty
     private String ACode;

     @Column(nullable = false)
     private String aPass;
     @ManyToOne
     @JoinColumn(name="orgId")
     private Organization org;

	
	public Admin(Integer aId, String aCode, String aPass, Organization org) {
		super();
		this.aId = aId;
		this.ACode = aCode;
		this.aPass = aPass;
		this.org = org;
	}
	@Override
	public String toString() {
		return "Admin [aId=" + aId + ", aCode=" + ACode + ", aPass=" + aPass + ", org=" + org + "]";
	}
	public String getaCode() {
		return ACode;
	}
	public void setaCode(String aCode) {
		this.ACode = aCode;
	}
	public String getaPass() {
		return aPass;
	}
	public void setaPass(String aPass) {
		this.aPass = aPass;
	}
	public Organization getOrg() {
		return org;
	}
	public void setOrg(Organization org) {
		this.org = org;
	}
    public Admin() {
    	super();
    }
 	
     
     
	
}
