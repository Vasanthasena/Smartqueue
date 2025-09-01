package com.project.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class QueueTicketDto {

	@JsonProperty("uId")
	private Integer uId;
	@JsonProperty("sId")
	private Integer sId;
	@JsonProperty("cId")
	private Integer cId;
	public Integer getuId() {
		return uId;
	}
	public void setuId(Integer uId) {
		this.uId = uId;
	}
	public Integer getsId() {
		return sId;
	}
	public void setsId(Integer sId) {
		this.sId = sId;
	}
	public Integer getcId() {
		return cId;
	}
	public void setcId(Integer cId) {
		this.cId = cId;
	}
	public QueueTicketDto(Integer oId, Integer sId, Integer cId) {
		super();
		this.uId = oId;
		this.sId = sId;
		this.cId = cId;
	}
	@Override
	public String toString() {
		return "QueueTicketDto [oId=" + uId + ", sId=" + sId + ", cId=" + cId + "]";
	}


}
