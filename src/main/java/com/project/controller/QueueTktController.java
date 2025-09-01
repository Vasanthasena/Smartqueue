package com.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.QueueTicketDto;
import com.project.entity.QueueTicket;
import com.project.service.IQueueTicketImpl;

@RestController
@RequestMapping("/tickets")
@CrossOrigin("*")
public class QueueTktController {

	@Autowired
	IQueueTicketImpl service;
	
	@PostMapping("/book")
	public QueueTicket book(@RequestBody QueueTicketDto dto ) {
		return service.bookTkt(dto.getuId(),dto.getsId(),dto.getcId());
	}
	@GetMapping("/getall/{id}")
	public List<QueueTicket> getall(@PathVariable Integer id){
		return service.getQueue(id);
	}
	@PutMapping("updateprog/{id}")
	public QueueTicket updateStatusProgress(@PathVariable Integer id) {
		return service.updateStatusToProgress(id);
	}
	@PutMapping("updatecomp/{id}")
	public QueueTicket updateStatusComplete(@PathVariable Integer id) {
		return service.updateStatusComplete(id);
	}
	@GetMapping("getpos/{tId}")
	public Integer getPos(@PathVariable Integer tId) {
		return service.getPosition(tId);
	}
	@DeleteMapping("/delete/{id}")
	public String deleteTkt(@PathVariable Integer id) {
		return service.deleteTkt(id);
	}
	
	
}
