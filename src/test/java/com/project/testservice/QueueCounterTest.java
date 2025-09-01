package com.project.testservice;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.project.dto.Counterdto;
import com.project.entity.Counter;
import com.project.entity.Organization;
import com.project.entity.Services;
import com.project.repository.Counterrepo;
import com.project.repository.Orgrepo;
import com.project.repository.Servicesrepo;
import com.project.service.ICounterServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class QueueCounterTest {

    @Mock
    private Counterrepo counterrepo;

    @Mock
    private Orgrepo orgrepo;

    @Mock
    private Servicesrepo servicesrepo;

    @InjectMocks
    private ICounterServiceImpl counterService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testAddCounter_Success() {
//        Counterdto dto = new Counterdto();
//        dto.setcName("Counter A");
//        dto.setoId(1);
//        dto.setsId(101);
//
//        Organization org = new Organization();
//        org.setOrgId(1);
//        org.setOrgName("Test Org");
//
//        Services service = new Services();
//        service.setSId(101);
//        service.setSname("Test Service");
//
//        Counter expectedCounter = new Counter();
//        expectedCounter.setcName("Counter A");
//        expectedCounter.setOrg(org);
//        expectedCounter.setService(service);
//
//        when(orgrepo.findById(1)).thenReturn(Optional.of(org));
//        when(servicesrepo.findById(101)).thenReturn(Optional.of(service));
//        when(counterrepo.save(any(Counter.class))).thenReturn(expectedCounter);
//
//        Counter result = counterService.add(dto);
//
//        assertNotNull(result);
//        assertEquals("Counter A", result.getcName());
//        assertEquals("Test Org", result.getOrg().getOrgName());
//        assertEquals("Test Service", result.getService().getSname());
    }

    @Test
    public void testGetAllCounter() {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        when(counterrepo.findAll()).thenReturn(Arrays.asList(c1, c2));

        List<Counter> result = counterService.getAllCounter();

        assertEquals(2, result.size());
    }

    @Test
    public void testGetCounterByOrg() {
        Counter c1 = new Counter();
        when(counterrepo.findByOrg_OrgId(1)).thenReturn(Arrays.asList(c1));

        List<Counter> result = counterService.getCounterByOrg(1);

        assertEquals(1, result.size());
    }

    @Test
    public void testDeleteCounter_Found() {
        Counter c = new Counter();
        when(counterrepo.findById(1)).thenReturn(Optional.of(c));

        String result = counterService.deleteCounter(1);

        verify(counterrepo).deleteById(1);
        assertEquals("Deleted Successfully", result);
    }

    @Test
    public void testDeleteCounter_NotFound() {
        when(counterrepo.findById(99)).thenReturn(Optional.empty());

        String result = counterService.deleteCounter(99);

        assertEquals("Counter Id Not Found", result);
    }

    @Test
    public void testDeleteByCname() {
        when(counterrepo.deleteByCName("Counter A")).thenReturn(1L);

        long result = counterService.deleteByCname("Counter A");

        assertEquals(1L, result);
    }
}
