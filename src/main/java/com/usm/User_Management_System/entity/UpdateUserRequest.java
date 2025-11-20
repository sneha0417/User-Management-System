package com.usm.User_Management_System.entity;

import lombok.Data;

import java.util.List;

@Data
public class UpdateUserRequest {
    private String name;
    private String email;
    private String password;
    private List<String> roles;
}
