package com.project.entity;

import java.time.LocalDateTime;

import com.project.enums.Tkttype;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class QueueTicket {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer tktId;
	@ManyToOne
	@JoinColumn(name="Uid")
	private Users users;
	@ManyToOne
	@JoinColumn(name="sId")
	private Services services;
	@ManyToOne
	@JoinColumn(name="cId")
	private Counter counter;	
	@Column(nullable = false)
	private LocalDateTime time;
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Tkttype tktType;
	@Column(nullable = false)
	private Integer position;
	
	
	
	
	



	public void setUsers(Users users) {
		this.users = users;
	}




	public void setServices(Services services) {
		this.services = services;
	}




	public void setTime(LocalDateTime time) {
		this.time = time;
	}




	public void setTktType(Tkttype tktType) {
		this.tktType = tktType;
	}




	public void setPosition(Integer position) {
		this.position = position;
	}




	public QueueTicket() {
		super();
	}




	public QueueTicket(Users users, Services services, LocalDateTime time, Tkttype tktType, Integer position) {
		super();
		this.users = users;
		this.services = services;
		this.time = time;
		this.tktType = tktType;
		this.position = position;
	}




	public Integer getTktId() {
		return tktId;
	}




	public Users getUsers() {
		return users;
	}




	public Services getServices() {
		return services;
	}




	public LocalDateTime getTime() {
		return time;
	}




	public Tkttype getTktType() {
		return tktType;
	}




	public Integer getPosition() {
		return position;
	}




	public Counter getCounter() {
		return counter;
	}




	public void setCounter(Counter counter) {
		this.counter = counter;
	}




	@Override
	public String toString() {
		return "QueueTicket [tktId=" + tktId + ", users=" + users + ", services=" + services + ", time=" + time
				+ ", tktType=" + tktType + ", position=" + position + "]";
	}
	
	
}
