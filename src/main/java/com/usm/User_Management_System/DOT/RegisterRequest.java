package com.usm.User_Management_System.DOT;

import java.util.List;

import lombok.Data;

@Data
public class RegisterRequest  {

	private String name;
    private String email;
    private String password;
    private List<String> roles;
}
