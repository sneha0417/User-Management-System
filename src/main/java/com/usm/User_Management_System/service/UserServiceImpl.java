package com.usm.User_Management_System.service;

import java.util.List;

import com.usm.User_Management_System.DOT.LoginRequest;
import com.usm.User_Management_System.DOT.RegisterRequest;
import com.usm.User_Management_System.DOT.UserResponse;
import com.usm.User_Management_System.exception.EmailAlreadyExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


import com.usm.User_Management_System.entity.User;
import com.usm.User_Management_System.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {
	

	@Autowired
	private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    //get all users method
    public List<User> getUser() {
        return userRepository.findAll();

    }
    //add users method

    @Override
    public UserResponse registerUser(RegisterRequest request) {

        //check the existing email
        if (userRepository.existsByEmail(request.getEmail()))
        {
            throw  new EmailAlreadyExistsException("Email is already exist in database "+ request.getEmail());
        }

        //2. build entity and encode password

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));


        //set roles if provise or else it set the deafule user;

        List<String> roles= request.getRoles();
        if(roles == null || roles.isEmpty())
        {
            user.setRoles(List.of("USER"));
        }
        else
        {
            user.setRoles(roles);
        }

        //save all data

        User saved =userRepository.save(user);

        //map users for response its not incluse in password
        UserResponse response = new UserResponse();
        response.setId(saved.getId());
        response.setUsername(saved.getName());
        response.setEmail(saved.getEmail());
        response.setRoles(saved.getRoles());
        response.setCreatedAt(saved.getCreatedAt());
        response.setModifiedAt(saved.getModifiedAt());

        return response;

    }

    @Override
    public String loginUser(LoginRequest request) {
        throw new UnsupportedOperationException("loginuser not implemeted yet") ;
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deleteUserById(Long id) {
        if(!userRepository.existsById(id))
        {
            throw  new RuntimeException("User is not found with id :"+ id);
        }
        userRepository.deleteById(id);
    }


    @PreAuthorize("hasRole('ADMIN')")
    public void updateUserId(Long id, String name, String email, String password, List<String> roles, boolean isAdmin) {

        User user = userRepository.findById(id)
                .orElseThrow( () -> new RuntimeException("User is not found with id "+id));

        if(isAdmin && roles != null)
        {
            user.setRoles(roles);
        }

        if(name != null && !name.isEmpty())user.setName(name);
        if(email != null && !email.isEmpty())user.setEmail(email);
        if(password != null && !password.isEmpty()) user.setPassword(passwordEncoder.encode(password));

        userRepository.save(user);

    }
}
