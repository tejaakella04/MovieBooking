package com.tcs.user.service;


import com.tcs.user.model.User;

public interface UserService {
	User register(User user); 
	String login(String username, String password);

}
