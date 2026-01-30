package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Users;
import com.demo.service.UsersService;

@RestController
public class UserController {
//	@GetMapping("/user")  //http://localhost:8080/user
//	public String getUser() {
//		return "hey !!!! user welcome to user ";
//	}
//	
//	@GetMapping("/admin")
//	public String getadmin() {
//		return "hey !!!! user welcome to Admin";
//	}
	
	
	private UsersService service;
	@Autowired
	public UserController(UsersService service) {
		this.service=service;
	}
	
     @PostMapping("/register") //http://localhost:8080/register
	public ResponseEntity<String > registerUser(@RequestBody Users u){
    	 boolean status=service.savesUser(u);
    	 if(status) {
    		 return new ResponseEntity<>("registration success",HttpStatus.CREATED);
    		 
    	 }else {
    		 return new ResponseEntity<>("registration failed",HttpStatus.INTERNAL_SERVER_ERROR);
    	 }
		
	}
	
	
}