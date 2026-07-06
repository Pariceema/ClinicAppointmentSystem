package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity.User;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{

	@Autowired
	private UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user=userRepository.findByEmail(username)
				.orElseThrow(()->new UsernameNotFoundException("User not found"));
		return org.springframework.security.core.userdetails.User
		        .withUsername(user.getEmail())
		        .password(user.getPassword())
		        .roles(user.getRole().name())
		        .build();
	}

}
