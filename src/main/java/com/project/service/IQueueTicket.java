package com.project.service;

import java.util.List;

import com.project.entity.QueueTicket;

public interface IQueueTicket {

	public QueueTicket bookTkt(Integer uId,Integer sId,Integer cId);
	
	public List<QueueTicket> getQueue(Integer sId);
	
	public QueueTicket updateStatusToProgress(Integer tId);
	
	public QueueTicket updateStatusComplete(Integer tId);
	
	public String deleteTkt(Integer tId);
	
	public Integer getPosition(Integer tId);
	

}
