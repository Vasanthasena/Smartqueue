package com.project.testservice;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;
import java.util.Arrays;

import com.project.dto.Admindto;
import com.project.entity.Admin;
import com.project.entity.Organization;
import com.project.repository.Adminrepo;
import com.project.repository.Orgrepo;
import com.project.service.AdminServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class AdminServiceTest {

    @Mock
    private Orgrepo orgRepo;

    @Mock
    private Adminrepo adminRepo;

    @InjectMocks
    private AdminServiceImpl adminService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCheckAdmin_Success() {
        Admindto dto = new Admindto();
        dto.setaCode("A123");
        dto.setaPass("adminpass");

        Organization org = new Organization();
        org.setOrgId(1);

        Admin admin = new Admin();
        admin.setaCode("A123");
        admin.setaPass("adminpass");

        when(orgRepo.findById(1)).thenReturn(Optional.of(org));
        when(adminRepo.findByOrg_OrgId(1)).thenReturn(List.of(admin));
        when(adminRepo.findByACode("A123")).thenReturn(Optional.of(admin));

        Admin result = adminService.checkAdmin(dto, 1);

        assertNotNull(result);
        assertEquals("A123", result.getaCode());
        assertEquals(org, result.getOrg());
    }

    @Test
    public void testCheckAdmin_AdminNotFound() {
        Admindto dto = new Admindto();
        dto.setaCode("A999");
        dto.setaPass("adminpass");

        Organization org = new Organization();
        org.setOrgId(1);

        when(orgRepo.findById(1)).thenReturn(Optional.of(org));
        when(adminRepo.findByACode("A999")).thenReturn(Optional.empty());

        Exception ex = assertThrows(RuntimeException.class, () -> {
            adminService.checkAdmin(dto, 1);
        });

        assertEquals("No Admin Found", ex.getMessage());
    }

    @Test
    public void testCheckAdmin_AdminNotInOrg() {
        Admindto dto = new Admindto();
        dto.setaCode("A123");
        dto.setaPass("adminpass");

        Organization org = new Organization();
        org.setOrgId(1);

        Admin admin = new Admin();
        admin.setaCode("A123");
        admin.setaPass("adminpass");

        when(orgRepo.findById(1)).thenReturn(Optional.of(org));
        when(adminRepo.findByOrg_OrgId(1)).thenReturn(List.of()); 
        when(adminRepo.findByACode("A123")).thenReturn(Optional.of(admin));

        Exception ex = assertThrows(RuntimeException.class, () -> {
            adminService.checkAdmin(dto, 1);
        });

        assertEquals("Admin Not Found In Given Organization", ex.getMessage());
    }

    @Test
    public void testCheckAdmin_InvalidPassword() {
        Admindto dto = new Admindto();
        dto.setaCode("A123");
        dto.setaPass("wrongpass");

        Organization org = new Organization();
        org.setOrgId(1);

        Admin admin = new Admin();
        admin.setaCode("A123");
        admin.setaPass("correctpass");

        when(orgRepo.findById(1)).thenReturn(Optional.of(org));
        when(adminRepo.findByOrg_OrgId(1)).thenReturn(List.of(admin));
        when(adminRepo.findByACode("A123")).thenReturn(Optional.of(admin));

        Exception ex = assertThrows(RuntimeException.class, () -> {
            adminService.checkAdmin(dto, 1);
        });

        assertEquals("Invalid Password", ex.getMessage());
    }

    @Test
    public void testFindByOrgId() {
        Admin a1 = new Admin();
        Admin a2 = new Admin();

        when(adminRepo.findByOrg_OrgId(1)).thenReturn(Arrays.asList(a1, a2));

        List<Admin> result = adminService.findByOrgId(1);

        assertEquals(2, result.size());
    }
}
