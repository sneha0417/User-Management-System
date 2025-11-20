package com.usm.User_Management_System.service;

import com.usm.User_Management_System.DOT.LoginRequest;
import com.usm.User_Management_System.DOT.RegisterRequest;
import com.usm.User_Management_System.DOT.UserResponse;

public interface UserService {

	UserResponse registerUser(RegisterRequest request);
	String loginUser(LoginRequest request);
}
