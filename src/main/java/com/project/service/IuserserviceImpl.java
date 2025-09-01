package com.project.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.project.dto.Logindto;
import com.project.entity.Users;
import com.project.repository.Usersrepo;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class IuserserviceImpl implements Iuserservice {

    @Autowired
    private Usersrepo repo1;

    @Override
    public Users addUser(Users user) {
        return repo1.save(user);
    }
    

	@Override
	public Users checkUser(Logindto dto) {
		//String ans="";
		Optional<Users> op1 = repo1.findByUMail(dto.getName());
		if(op1.isEmpty()) {
			return op1.orElseThrow(()-> new RuntimeException("No Users Found Please Signup"));
		}
		Users user = op1.get();
		String pass = user.getUpass();
		if(pass.equals(dto.getPass())) {
			//ans=user.getUname();
		}
		return op1.get();
	}
}
