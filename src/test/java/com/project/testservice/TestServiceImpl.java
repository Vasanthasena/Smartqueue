package com.project.testservice;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import java.util.Arrays;
import java.util.List;

import com.project.dto.Servicedto;
import com.project.entity.Organization;
import com.project.entity.Services;
import com.project.repository.Orgrepo;
import com.project.repository.Servicesrepo;
import com.project.service.ServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class TestServiceImpl {

    @Mock
    private Servicesrepo servicesRepo;

    @Mock
    private Orgrepo orgRepo;

    @InjectMocks
    private ServiceImpl serviceImpl;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testAddService_Success() {
        Servicedto dto = new Servicedto();
        dto.setoId(1);
        dto.setsName("Electricity");

        Organization org = new Organization();
        org.setOrgId(1);

        Services service = new Services();
        service.setOrg(org);
        service.setsName("Electricity");

        when(orgRepo.findById(1)).thenReturn(Optional.of(org));
        when(servicesRepo.save(any(Services.class))).thenReturn(service);

        Services result = serviceImpl.addService(dto);

        assertNotNull(result);
        assertEquals("Electricity", result.getsName());
        assertEquals(org, result.getOrg());
    }

    @Test
    public void testGetAllServicesByOrgId_Success() {
        Organization org = new Organization();
        org.setOrgId(1);

        Services s1 = new Services();
        Services s2 = new Services();

        when(orgRepo.findById(1)).thenReturn(Optional.of(org));
        when(servicesRepo.findByOrg_OrgId(1)).thenReturn(Arrays.asList(s1, s2));

        List<Services> result = serviceImpl.getAllServicesByOrgId(1);

        assertEquals(2, result.size());
    }

    @Test
    public void testGetByServiceId_Success() {
//        Services service = new Services();
//        service.setSId(101);
//        service.setsName("Water");
//
//        when(servicesRepo.findById(101)).thenReturn(Optional.of(service));
//
//        Services result = serviceImpl.getByServiceId(101);
//
//        assertNotNull(result);
//        assertEquals("Water", result.getsName());
    }

    @Test
    public void testUpdateServices_Success() {
//        Servicedto dto = new Servicedto();
//        dto.setoId(1);
//        dto.setsName("Updated Service");
//
//        Services existingService = new Services();
//        existingService.setSId(101);
//        existingService.setsName("Old Service");
//
//        Organization org = new Organization();
//        org.setOrgId(1);
//
//        when(servicesRepo.findById(101)).thenReturn(Optional.of(existingService));
//        when(orgRepo.findById(1)).thenReturn(Optional.of(org));
//        when(servicesRepo.save(any(Services.class))).thenReturn(existingService);
//
//        Services result = serviceImpl.updateServices(101, dto);
//
//        assertEquals("Updated Service", result.getsName());
//        assertEquals(org, result.getOrg());
    }

    @Test
    public void testDeleteServices_Found() {
        Services service = new Services();
        when(servicesRepo.findById(101)).thenReturn(Optional.of(service));

        String result = serviceImpl.deleteServices(101);

        verify(servicesRepo).deleteById(101);
        assertEquals("Deleted successFully", result);
    }

    @Test
    public void testDeleteServices_NotFound() {
        when(servicesRepo.findById(999)).thenReturn(Optional.empty());

        String result = serviceImpl.deleteServices(999);

        assertEquals("ServiceId Not Found", result);
    }

    @Test
    public void testDeleteServiceByName() {
        when(servicesRepo.deleteBySName("Electricity")).thenReturn(1L);

        long result = serviceImpl.deleteServiceByName("Electricity");

        assertEquals(1L, result);
    }
}
