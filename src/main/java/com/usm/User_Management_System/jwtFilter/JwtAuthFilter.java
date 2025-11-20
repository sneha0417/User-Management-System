package com.usm.User_Management_System.jwtFilter;

import com.usm.User_Management_System.jwt.JwtUtil;
import com.usm.User_Management_System.jwt.SecurityConfig;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;


@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private JwtUtil jwtUtil;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

         String authHeader = request.getHeader("Authorization");

        //check the auth header is prensr in header and start with bearer

        if(authHeader != null && authHeader.startsWith("Bearer "))
        {
            String token =authHeader.substring(7);

            String email = jwtUtil.extractUsername(token);

           if(email != null && !jwtUtil.isTokenExpired(token))
           {
               List<String> roles =jwtUtil.extractRoles(token);

               var authorities = roles.stream()
                       .map(role -> new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_" + role))
                       .toList();

               UserDetails userDetails = userDetailsService.loadUserByUsername(email);

               UsernamePasswordAuthenticationToken auth =
                       new UsernamePasswordAuthenticationToken(
                               userDetails,
                               null,
                               authorities
                       );

               SecurityContextHolder.getContext().setAuthentication(auth);


           }

        }

        filterChain.doFilter(request,response);





    }
}
