package com.usm.User_Management_System.entity;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;


@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String name;
	
	@Column (nullable = false, unique = true)
	private String email;
	private String password;

    @ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(
			name = 	"user_roles",
			joinColumns = @JoinColumn(name = "user_id"))
	@Column(name = "role")
	private List<String> roles;
	
	private LocalDateTime createdAt;
	private LocalDateTime modifiedAt;
	
	
	
	public User(String name, String email, String password) {
		        this.name = name;
				this.email=email;
				this.password=password;
	}

	@PrePersist
	public void onCreate()
	{
		this.createdAt = LocalDateTime.now();
		this.modifiedAt = LocalDateTime.now();
	}
	
	@PreUpdate
	public void onUpdate()
	{
		this.modifiedAt = LocalDateTime.now();
	}
	
}
