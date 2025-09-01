package com.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.dto.Counterdto;
import com.project.entity.Counter;
import com.project.entity.Organization;
import com.project.entity.Services;
import com.project.repository.Counterrepo;
import com.project.repository.Orgrepo;
import com.project.repository.Servicesrepo;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ICounterServiceImpl implements ICounterservice{

	@Autowired
	private Counterrepo repo;
	@Autowired
	private Orgrepo oRepo;
	@Autowired
	private Servicesrepo sRepo;
	@Override
	public Counter add(Counterdto cnt) {
		System.out.println(cnt.getcName());
		System.out.println(cnt.getoId());
		System.out.println(cnt.getsId());
		Organization org = oRepo.findById(cnt.getoId()).orElseThrow(()->new RuntimeException("No Organizations Found"));
		Services ser = sRepo.findById(cnt.getsId()).orElseThrow(()->new RuntimeException("No Services Found"));
		Counter cnt1 = new Counter();
		cnt1.setcName(cnt.getcName());
		cnt1.setOrg(org);
		cnt1.setService(ser);
		return repo.save(cnt1);
	}
	@Override
	public List<Counter> getAllCounter() {
		return repo.findAll();
	}
	@Override
	public List<Counter> getCounterByOrg(Integer Oid) {
		return repo.findByOrg_OrgId(Oid);
	}
	@Override
	public List<Counter> getCounterBySer(Integer Sid) {
		return repo.findByService_SId(Sid);
	}
	@Override
	public String deleteCounter(Integer Cid) {
		String ans="";
		if(repo.findById(Cid).isPresent()) {
			repo.deleteById(Cid);
			ans="Deleted Successfully";
		}else {
			ans="Counter Id Not Found";
		}
		return ans;
	}
	@Override
	public List<Counter> getCounterBySerName(String sName) {
		return repo.findByService_SName(sName);
	}
	@Override
	public long deleteByCname(String cName) {
		return repo.deleteByCName(cName);
	}
	
	

}
