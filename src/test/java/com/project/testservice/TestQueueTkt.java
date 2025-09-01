package com.project.testservice;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.List;

import com.project.entity.Counter;
import com.project.entity.QueueTicket;
import com.project.entity.Services;
import com.project.entity.Users;
import com.project.enums.Tkttype;
import com.project.repository.Counterrepo;
import com.project.repository.QueueTicketrepo;
import com.project.repository.Servicesrepo;
import com.project.repository.Usersrepo;
import com.project.service.IQueueTicketImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class TestQueueTkt {

    @Mock
    private QueueTicketrepo qRepo;

    @Mock
    private Usersrepo uRepo;

    @Mock
    private Servicesrepo sRepo;

    @Mock
    private Counterrepo cRepo;

    @InjectMocks
    private IQueueTicketImpl queueService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testBookTkt_NewTicket_Pos1() {
        
    }

    @Test
    public void testBookTkt_ExistingTicket_PosIncremented() {
        Users user = new Users();
        Services service = new Services();
        Counter counter = new Counter();

        QueueTicket lastTicket = new QueueTicket();
        lastTicket.setPosition(5);

        when(uRepo.findById(anyInt())).thenReturn(Optional.of(user));
        when(sRepo.findById(anyInt())).thenReturn(Optional.of(service));
        when(cRepo.findById(anyInt())).thenReturn(Optional.of(counter));
        when(qRepo.findTopByServices_SIdOrderByPositionDesc(anyInt())).thenReturn(lastTicket);

        when(qRepo.save(any(QueueTicket.class))).thenAnswer(invocation -> invocation.getArgument(0));

        QueueTicket result = queueService.bookTkt(1, 101, 201);

        assertEquals(6, result.getPosition());
    }
}
