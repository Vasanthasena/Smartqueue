package com.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.dto.Counterdto;
import com.project.entity.Counter;
import com.project.service.ICounterServiceImpl;

@RestController
@RequestMapping("/counter")
@CrossOrigin("*")
public class CounterController {
	@Autowired
	private ICounterServiceImpl service;
	
	@PostMapping("/add")
	public Counter addCounter(@RequestBody Counterdto cnt) {
	    return service.add(cnt);
	}

	@GetMapping("/getall")
	public List<Counter> getAllCounter(){
		return service.getAllCounter();
	}
	@GetMapping("/getallbyorg/{Oid}")
	public List<Counter> getCounterByOrg(@PathVariable Integer Oid){
		return service.getCounterByOrg(Oid);
				}
	@GetMapping("/getallbyser/{sid}")
	public List<Counter> getCounterBySer(@PathVariable Integer sid){
		return service.getCounterBySer(sid);
	}
	@GetMapping("/getallbysername/{sName}")
	public List<Counter> getCountersBySerName(@PathVariable String sName){
		return service.getCounterBySerName(sName);
	}
	@DeleteMapping("/delete/{cId}")
	public String deleteCounter(@PathVariable Integer cId) {
		return service.deleteCounter(cId);
	}
	@DeleteMapping("/delete/deletname/{cName}")
	public long deleteCounterByName(@PathVariable String cName) {
		return service.deleteByCname(cName);
	}
	
}
