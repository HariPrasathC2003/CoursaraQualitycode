package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.User;
import com.app.service.UserService;


@CrossOrigin("http://localhost:5173/")
@RestController
@RequestMapping("/api/user")
public class UserController {

	@Autowired
	private UserService userservice;


	@PostMapping 
	public String userlogin(@RequestBody User u) {
		return userservice.addLogin(u);
	}
	
	

	@GetMapping
	public List<User> getdata(){
		return userservice.getAlluser();
	}
	
	@DeleteMapping
	public String deleteuser(@RequestParam int id) {
		return userservice.deleteUser(id);
		
	}

}
