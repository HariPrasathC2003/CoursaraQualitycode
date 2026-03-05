package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.entity.User;
import com.app.repo.UserRepo;

@Service
public class UserService {

	@Autowired
	private UserRepo usersepo;
	
	

	public String addLogin(User login) {
		User l=usersepo.getUserName(login.getUserName());
		if(l==null) {
			return "Username not found";
		}
		if (l.getPassword().equals(login.getPassword())) {
			return "ok";
		}
		return "Invalid Password";
	}
 
	
	
	
	
	

	public String addUser(User u) {

		usersepo.save(u);
		return "Data saved";

	}

	public List<User> getAlluser() {
		return usersepo.findAll();
	}

	public String deleteUser(int id) {
		User u = usersepo.findById(id).orElse(null);
		usersepo.delete(u);
		return "User deleted....";
	}



}
