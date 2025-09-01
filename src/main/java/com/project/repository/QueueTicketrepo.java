package com.project.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.entity.QueueTicket;

public interface QueueTicketrepo extends JpaRepository<QueueTicket, Integer> {

	List<QueueTicket> findByServices_SIdAndPositionGreaterThanOrderByPositionAsc(Integer sId, int position);
	List<QueueTicket> findByServices_SIdOrderByPositionAsc(Integer sId);
	QueueTicket findTopByServices_SIdOrderByPositionDesc(Integer sId);

	
	
}
