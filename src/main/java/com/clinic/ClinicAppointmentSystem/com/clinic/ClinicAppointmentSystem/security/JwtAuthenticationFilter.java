package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter{

	@Autowired
    private JwtService jwtService;
	
	@Autowired
	private CustomUserDetailsService customUserDetailsService;

	@Override
	protected void doFilterInternal(HttpServletRequest request,
	                                HttpServletResponse response,
	                                FilterChain filterChain)
	        throws ServletException, IOException {

	    String authHeader = request.getHeader("Authorization");

	    // Agar header nahi hai ya Bearer nahi hai to aage bhej do
	    if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	        filterChain.doFilter(request, response);
	        return;
	    }

	    // Yahan tak aane ka matlab Bearer Token hai
	    String token = authHeader.substring(7);

	    String email = jwtService.extractEmail(token);

	    UserDetails userDetails = customUserDetailsService.loadUserByUsername(email);
	    
	    UsernamePasswordAuthenticationToken authentication =
	            new UsernamePasswordAuthenticationToken(
	                    userDetails,
	                    null,
	                    userDetails.getAuthorities()
	            );
	    SecurityContextHolder.getContext().setAuthentication(authentication);
	    
	    System.out.println(authentication.getAuthorities());
	    filterChain.doFilter(request, response);
	}
    }

