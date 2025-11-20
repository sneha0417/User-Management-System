package com.usm.User_Management_System.controller;

import com.usm.User_Management_System.DOT.LoginRequest;
import com.usm.User_Management_System.DOT.LoginResponse;
import com.usm.User_Management_System.DOT.RegisterRequest;
import com.usm.User_Management_System.DOT.UserResponse;
import com.usm.User_Management_System.service.AuthService;
import com.usm.User_Management_System.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterRequest request)
    {
        UserResponse response = userService.registerUser(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse>login(@RequestBody LoginRequest request)
    {

         String token = authService.authenciate(request.getEmail(),request.getPassword());

         LoginResponse response = new LoginResponse();
         response.setToken(token);
         response.setMessage("Login Successful");

         return ResponseEntity.ok(response);

    }
}
