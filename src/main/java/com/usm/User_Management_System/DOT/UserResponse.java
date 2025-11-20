package com.usm.User_Management_System.DOT;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class UserResponse {

	private Long Id;
	private String username;
	private String email;
	private String password;
	private List<String> roles;
	private LocalDateTime createdAt;
	private LocalDateTime modifiedAt;

}
