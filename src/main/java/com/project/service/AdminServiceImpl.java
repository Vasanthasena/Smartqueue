package com.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.Admindto;
import com.project.entity.Admin;
import com.project.entity.Organization;
import com.project.repository.Adminrepo;
import com.project.repository.Orgrepo;

@Service
public class AdminServiceImpl implements Iadmin {

    @Autowired
    private Orgrepo orgRepo;

    @Autowired
    private Adminrepo adminRepo;

    @Override
    public Admin checkAdmin(Admindto admin, Integer oId) {
        Organization org = orgRepo.findById(oId)
            .orElseThrow(() -> new RuntimeException("Organization not found"));

        List<Admin> adminsInOrg = adminRepo.findByOrg_OrgId(oId);
        Optional<Admin> adminOpt = adminRepo.findByACode(admin.getaCode());

        if (adminOpt.isEmpty()) {
            throw new RuntimeException("No Admin Found");
        }

        Admin dbAdmin = adminOpt.get();

        if (!adminsInOrg.contains(dbAdmin)) {
            throw new RuntimeException("Admin Not Found In Given Organization");
        }

        if (!dbAdmin.getaPass().equals(admin.getaPass())) {
            throw new RuntimeException("Invalid Password");
        }

        dbAdmin.setOrg(org);
        return dbAdmin;
    }

    @Override
    public List<Admin> findByOrgId(Integer oId) {
        return adminRepo.findByOrg_OrgId(oId);
    }
}
