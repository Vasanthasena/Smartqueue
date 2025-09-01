package com.project.service;

import java.util.List;

import com.project.dto.Servicedto;
import com.project.entity.Services;

public interface IService {

	public Services addService(Servicedto dto);
	public List<Services> getAllServicesByOrgId(Integer oId);
	public Services getByServiceId(Integer sId);
	public Services updateServices(Integer sId,Servicedto dto);
	public String deleteServices(Integer sId);
	public long deleteServiceByName(String sName);
	
	
}
