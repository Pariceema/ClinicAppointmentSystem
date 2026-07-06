package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.security.JwtAuthenticationFilter;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
@Configuration
public class SecurityConfig {
    
	@Autowired
	private JwtAuthenticationFilter jwtAuthenticationFilter;
	@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth

            		.requestMatchers(
            		        "/users/register",
            		        "/users/login",
            		        "/users/token",
            		        "/swagger-ui/**",
            		        "/swagger-ui.html",
            		        "/v3/api-docs/**",
            		        "/api-docs/**"
            		).permitAll()
            	    // Doctors
            	    .requestMatchers(HttpMethod.POST, "/doctors").hasRole("ADMIN")
            	    .requestMatchers(HttpMethod.PUT, "/doctors/**").hasRole("ADMIN")
            	    .requestMatchers(HttpMethod.DELETE, "/doctors/**").hasRole("ADMIN")
            	    .requestMatchers(HttpMethod.GET, "/doctors/**").hasAnyRole("ADMIN", "DOCTOR")

            	    // Patients
            	    .requestMatchers(HttpMethod.POST, "/patients").hasAnyRole("ADMIN", "PATIENT")
            	    .requestMatchers(HttpMethod.GET, "/patients/**").hasAnyRole("ADMIN", "DOCTOR", "PATIENT")
            	    .requestMatchers(HttpMethod.PUT, "/patients/**").hasAnyRole("ADMIN", "PATIENT")
            	    .requestMatchers(HttpMethod.DELETE, "/patients/**").hasRole("ADMIN")

            	    // Appointments
            	    .requestMatchers(HttpMethod.POST, "/appointments").hasAnyRole("ADMIN", "DOCTOR", "PATIENT")
            	    .requestMatchers(HttpMethod.GET, "/appointments/**").hasAnyRole("ADMIN", "DOCTOR", "PATIENT")
            	    .requestMatchers(HttpMethod.PUT, "/appointments/**").hasAnyRole("ADMIN", "DOCTOR")
            	    .requestMatchers(HttpMethod.DELETE, "/appointments/**").hasAnyRole("ADMIN", "DOCTOR", "PATIENT")
            	    .anyRequest().authenticated()
            	    );
        http.addFilterBefore(jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
	
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}
}
