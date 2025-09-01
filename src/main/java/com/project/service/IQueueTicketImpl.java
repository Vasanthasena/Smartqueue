package com.project.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.entity.Counter;
import com.project.entity.QueueTicket;
import com.project.entity.Users;
import com.project.enums.Tkttype;
import com.project.entity.Services;
import com.project.repository.Counterrepo;
import com.project.repository.QueueTicketrepo;
import com.project.repository.Servicesrepo;
import com.project.repository.Usersrepo;

@Service
public class IQueueTicketImpl implements IQueueTicket{

	@Autowired
	private QueueTicketrepo qRepo;
	@Autowired
	private Usersrepo uRepo;
	@Autowired
	private Servicesrepo sRepo;
	
	@Autowired
	private Counterrepo cRepo;
	
	public IQueueTicketImpl() {
		super();
	}
	
	@Override
	public QueueTicket bookTkt(Integer uId, Integer sId,Integer cId) {
		
		Users users = uRepo.findById(uId).orElseThrow(()->new RuntimeException("User Not Found For Given Id"));
		
		Services services = sRepo.findById(sId).orElseThrow(()->new RuntimeException("No Services Found"));
		Counter counter=cRepo.findById(cId).orElseThrow(()->new RuntimeException("Counter Not found"));
		
		QueueTicket lastTkt = qRepo.findTopByServices_SIdOrderByPositionDesc(cId);
		
		
		System.out.println("cId received: " + cId);
		
		int pos;
		if(lastTkt!=null) {
			pos=lastTkt.getPosition()+1;
			
		}
		else {
			pos=1;
		}
		
		QueueTicket tkt = new QueueTicket();
		tkt.setPosition(pos);
		tkt.setServices(services);
		tkt.setUsers(users);
		tkt.setCounter(counter);
		tkt.setTime(LocalDateTime.now());
		tkt.setTktType(Tkttype.WAITING);
	
		
		
		
		
		
		return qRepo.save(tkt);
	}

	@Override
	public List<QueueTicket> getQueue(Integer sId) {
		
		return qRepo.findByServices_SIdOrderByPositionAsc(sId);
	}

	@Override
	public QueueTicket updateStatusToProgress(Integer tId) {
		
		QueueTicket tkt  =qRepo.findById(tId).orElseThrow(()->new RuntimeException("No Ticket Found For Given Id"));
		
		tkt.setTktType(Tkttype.PROGRESS);
		
		return qRepo.save(tkt);
	}
	@Override
	public QueueTicket updateStatusComplete(Integer tId) {
		
		QueueTicket tkt  =qRepo.findById(tId).orElseThrow(()->new RuntimeException("No Ticket Found For Given Id"));
		
		tkt.setTktType(Tkttype.CLOSED);
		
		return qRepo.save(tkt);
	}

	@Override
	public String deleteTkt(Integer tId) {
	    if (!qRepo.findById(tId).isPresent()) {
	        return "No Ticket Found For Given Id";
	    }

	    QueueTicket deletedTicket = qRepo.findById(tId).get();
	    int deletedPosition = deletedTicket.getPosition();
	    Integer serviceId = deletedTicket.getServices().getsId();

	   
	    qRepo.deleteById(tId);

	 
	    List<QueueTicket> affectedTickets = qRepo.findByServices_SIdAndPositionGreaterThanOrderByPositionAsc(serviceId, deletedPosition);
	    for (QueueTicket ticket : affectedTickets) {
	        ticket.setPosition(ticket.getPosition() - 1);
	        qRepo.save(ticket);
	    }

	    return "Successfully Deleted and Reordered";
	}

	@Override
	public Integer getPosition(Integer tId) {
		QueueTicket tkt2 = qRepo.findById(tId).get();
		return tkt2.getPosition();
	}

	

}
