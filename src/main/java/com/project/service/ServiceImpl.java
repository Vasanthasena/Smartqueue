

package com.project.service;

import java.util.List;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.Servicedto;
import com.project.entity.Organization;
import com.project.entity.Services;
import com.project.repository.Orgrepo;
import com.project.repository.Servicesrepo;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ServiceImpl implements IService {

	@Autowired
	private Servicesrepo sRepo;
	@Autowired
	private Orgrepo oRepo;
	@Override
	public Services addService(Servicedto dto) {
		Organization o1 = oRepo.findById(dto.getoId()).orElseThrow(()->new RuntimeException("No Organization is Found For given ID"));
		Services service = new Services();
		service.setOrg(o1);
		service.setsName(dto.getsName());
		return sRepo.save(service);
	}

	@Override
	public List<Services> getAllServicesByOrgId(Integer oId) {
	oRepo.findById(oId).orElseThrow(()->new RuntimeException("No Organization found for Given Id"));
		return sRepo.findByOrg_OrgId(oId);
	}

	@Override
	public Services getByServiceId(Integer sId) {
		Services s1 = sRepo.findById(sId).orElseThrow(()->new RuntimeException("No Services Found For Given ID"));
		return s1;
	}

	@Override
	public Services updateServices(Integer sId, Servicedto dto) {
		Services op1 = sRepo.findById(sId).orElseThrow(()->new RuntimeException("No Services Found For Given ID"));
		Organization org = oRepo.findById(dto.getoId()).orElseThrow(()->new RuntimeException("No Organization Found For given ID"));
		
	    op1.setOrg(org);
	    op1.setsName(dto.getsName());
		return sRepo.save(op1);
	}

	@Override
	public String deleteServices(Integer sId) {
	
		String ans="";
		if(sRepo.findById(sId).isPresent()) {
			ans="Deleted successFully";
			sRepo.deleteById(sId);
		}
		else {
			ans="ServiceId Not Found";
		}
		return ans;
	}

	@Override
	public long deleteServiceByName(String sName) {
		return sRepo.deleteBySName(sName);
	}

}
