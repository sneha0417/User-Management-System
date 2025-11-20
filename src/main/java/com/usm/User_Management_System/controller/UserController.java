package com.usm.User_Management_System.controller;

import java.util.List;

import com.usm.User_Management_System.entity.UpdateUserRequest;
import com.usm.User_Management_System.jwt.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.usm.User_Management_System.entity.User;
import com.usm.User_Management_System.service.UserServiceImpl;

@RestController
public class UserController {

    @Autowired
    JwtUtil jwtUtil;


	@Autowired
     UserServiceImpl userSI;

    @PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/all-users")
	public List<User> getUser(){
	 return userSI.getUser();
		
	}


    @PutMapping("users/{id}")
    public ResponseEntity<String> updateUser( @PathVariable Long id,
                                              @RequestBody UpdateUserRequest updateUserRequest,
                                              @RequestHeader("Authorization") String token
    ){

        List<String> userRoles = jwtUtil.extractRoles(token.substring(7)); // remove "Bearer "
        boolean isAdmin = userRoles.contains("ADMIN");

       userSI.updateUserId(id,
               updateUserRequest.getName(),
               updateUserRequest.getEmail(),
               updateUserRequest.getPassword(),
               updateUserRequest.getRoles(),
               isAdmin);
       return  ResponseEntity.ok("User Updated Successfully");

    }

    @DeleteMapping("/users/{id}")
    public String DeleteUserById(@PathVariable Long id)

    {
        userSI.deleteUserById(id);
        return "UserID is " + id +" deleted by Admin";
    }
	
////	@PostMapping("/addUser")
//	public String adduser(
//			@RequestParam("name") String name,
//			@RequestParam("email") String email,
//			@RequestParam("password") String password
//			)
//	{
//		userSI.addUser(name,email,password);
//		return "User is added";
//	}
}
