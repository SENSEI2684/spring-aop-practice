package com.turing.jpa.service;

import com.turing.jpa.dto.UserDto;

public interface AuthService {
	public void register(UserDto userDto)throws Exception ;
	public String login(UserDto userDto); 
}
