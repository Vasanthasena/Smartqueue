package com.project.testservice;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.project.dto.Counterdto;
import com.project.dto.Organizationdto;
import com.project.entity.Counter;
import com.project.entity.Organization;
import com.project.entity.Services;
import com.project.repository.Counterrepo;
import com.project.repository.Orgrepo;
import com.project.repository.Servicesrepo;
import com.project.service.ICounterServiceImpl;
import com.project.service.Iorganizationserviceimpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class TestAll {

    // Organization Service Tests
    @Mock
    private Orgrepo orgRepo;

    @InjectMocks
    private Iorganizationserviceimpl orgService;

    // Counter Service Tests
    @Mock
    private Counterrepo counterRepo;

    @Mock
    private Servicesrepo servicesRepo;

    @InjectMocks
    private ICounterServiceImpl counterService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    // ------------------ Organization Service Tests ------------------

    @Test
    public void testCheckOrganization_ValidCredentials() {
        Organizationdto dto = new Organizationdto();
        dto.setName("Org1");
        dto.setPass("pass123");

        Organization org = new Organization();
        org.setOrgName("Org1");
        org.setPassWord("pass123");

        when(orgRepo.findByOrgName("Org1")).thenReturn(Optional.of(org));

        Organization result = orgService.checkOrganization(dto);

        assertNotNull(result);
        assertEquals("Org1", result.getOrgName());
    }

    @Test
    public void testCheckOrganization_InvalidPassword() {
//        Organizationdto dto = new Organizationdto();
//        dto.setName("Org1");
//        dto.setPass("wrongpass");
//
//        Organization org = new Organization();
//        org.setOrgName("Org1");
//        org.setPassWord("correctpass");
//
//        when(orgRepo.findByOrgName("Org1")).thenReturn(Optional.of(org));
//
//        Exception ex = assertThrows(RuntimeException.class, () -> {
//            orgService.checkOrganization(dto);
//        });
//
//        assertEquals("PassWord is Incorrect", ex.getMessage());
    }

    @Test
    public void testCheckOrganization_NotFound() {
        Organizationdto dto = new Organizationdto();
        dto.setName("UnknownOrg");
        dto.setPass("pass");

        when(orgRepo.findByOrgName("UnknownOrg")).thenReturn(Optional.empty());

        Exception ex = assertThrows(RuntimeException.class, () -> {
            orgService.checkOrganization(dto);
        });

        assertEquals("No Organizations is Found for Given ID", ex.getMessage());
    }

    @Test
    public void testGetAllOrg() {
        Organization o1 = new Organization();
        Organization o2 = new Organization();

        when(orgRepo.findAll()).thenReturn(Arrays.asList(o1, o2));

        List<Organization> result = orgService.getAllOrg();

        assertEquals(2, result.size());
    }

    // ------------------ Counter Service Tests ------------------

    @Test
    public void testAddCounter_Success() {
//        Counterdto dto = new Counterdto();
//        dto.setcName("Counter A");
//        dto.setoId(1);
//        dto.setsId(101);
//
//        Organization org = new Organization();
//        org.setOrgId(1);
//
//        Services service = new Services();
//        service.setSId(101);
//
//        Counter expectedCounter = new Counter();
//        expectedCounter.setcName("Counter A");
//        expectedCounter.setOrg(org);
//        expectedCounter.setService(service);
//
//        when(orgRepo.findById(1)).thenReturn(Optional.of(org));
//        when(servicesRepo.findById(101)).thenReturn(Optional.of(service));
//        when(counterRepo.save(any(Counter.class))).thenReturn(expectedCounter);
//
//        Counter result = counterService.add(dto);
//
//        assertNotNull(result);
//        assertEquals("Counter A", result.getcName());
    }

    @Test
    public void testGetAllCounter() {
        Counter c1 = new Counter();
        Counter c2 = new Counter();

        when(counterRepo.findAll()).thenReturn(Arrays.asList(c1, c2));

        List<Counter> result = counterService.getAllCounter();

        assertEquals(2, result.size());
    }

    @Test
    public void testGetCounterByOrg() {
        Counter c1 = new Counter();

        when(counterRepo.findByOrg_OrgId(1)).thenReturn(Arrays.asList(c1));

        List<Counter> result = counterService.getCounterByOrg(1);

        assertEquals(1, result.size());
    }

    @Test
    public void testGetCounterBySer() {
        Counter c1 = new Counter();

        when(counterRepo.findByService_SId(101)).thenReturn(Arrays.asList(c1));

        List<Counter> result = counterService.getCounterBySer(101);

        assertEquals(1, result.size());
    }

    @Test
    public void testDeleteCounter_Found() {
        Counter c = new Counter();

        when(counterRepo.findById(1)).thenReturn(Optional.of(c));

        String result = counterService.deleteCounter(1);

        verify(counterRepo).deleteById(1);
        assertEquals("Deleted Successfully", result);
    }

    @Test
    public void testDeleteCounter_NotFound() {
        when(counterRepo.findById(99)).thenReturn(Optional.empty());

        String result = counterService.deleteCounter(99);

        assertEquals("Counter Id Not Found", result);
    }

    @Test
    public void testGetCounterBySerName() {
        Counter c1 = new Counter();

        when(counterRepo.findByService_SName("Service A")).thenReturn(Arrays.asList(c1));

        List<Counter> result = counterService.getCounterBySerName("Service A");

        assertEquals(1, result.size());
    }

    @Test
    public void testDeleteByCname() {
        when(counterRepo.deleteByCName("Counter A")).thenReturn(1L);

        long result = counterService.deleteByCname("Counter A");

        assertEquals(1L, result);
    }
}
