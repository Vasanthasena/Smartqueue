package com.project.service;

import com.project.dto.Logindto;
import com.project.entity.Users;

public interface Iuserservice {
	

	public Users addUser(Users user);
	
	public Users checkUser(Logindto dto);
	
}
