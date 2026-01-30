package com.demo.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.dao.UsersDao;
import com.demo.model.Users;

@Service
public class UsersService implements UserDetailsService {
		private UsersDao dao;
	
	@Autowired
	public UsersService(UsersDao dao) {
		this.dao=dao;
	}
	
	@Autowired
	private BCryptPasswordEncoder pwdEncoder;
	
	public boolean savesUser(Users u) {
		
		String encoded=pwdEncoder.encode(u.getPassword()) ;
		u.setPassword(encoded); //encrypted form of password is created
		Users savedUser=dao.save(u);
		return savedUser.getUid()!=null;
	}

	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		Users us=dao.findByEmail(email);
		return new User(us.getEmail(),us.getPassword(),Collections.EMPTY_LIST);
	}
	
}