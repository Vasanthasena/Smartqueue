package com.project.service;

import java.util.List;

import com.project.dto.Counterdto;
import com.project.entity.Counter;

public interface ICounterservice {

	public Counter add(Counterdto cnt);
	
	public List<Counter> getAllCounter();
	
	public List<Counter> getCounterByOrg(Integer Oid);
	
	public List<Counter> getCounterBySer(Integer Sid);
	
	public String deleteCounter(Integer Cid);
	
	public List<Counter> getCounterBySerName(String sName);
	
	public long deleteByCname(String cName);
}
