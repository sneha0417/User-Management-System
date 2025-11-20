package com.usm.User_Management_System.service;

import com.usm.User_Management_System.entity.User;
import com.usm.User_Management_System.jwt.JwtUtil;
import com.usm.User_Management_System.repository.UserRepository;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.List;


@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;


    public String authenciate(String email, String password)
    {

        //check mail is prsent or not to login
        User user = userRepository.findByEmail(email)
                .orElseThrow( () -> new RuntimeException("Invalid email or password"));

        // check password is correct or not
        boolean isPasswordmatch = passwordEncoder.matches(password, user.getPassword());
        if(!isPasswordmatch)
        {
            throw  new RuntimeException(" Invalid email or password");
        }

        List<String> roles = user.getRoles();



        //if login id is correct then genertate the password

        return  jwtUtil.generateToken(user.getEmail(),roles);
    }
}
