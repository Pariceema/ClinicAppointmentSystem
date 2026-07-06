package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.LoginRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.LoginResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.UserRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.UserResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.security.JwtService;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	 	@Autowired
	    private UserService userService;
	 	
	 	@Autowired
	 	private JwtService jwtService;

	    @PostMapping("/register")
	    public UserResponseDTO register(@RequestBody UserRequestDTO requestDTO){

	        return userService.register(requestDTO);
}
	    @PostMapping("/login")
	    public LoginResponseDTO login(
	            @RequestBody LoginRequestDTO requestDTO){

	        return userService.login(requestDTO);
	    }
	    
	    @GetMapping("/token")
	    public String checkToken(@RequestParam String token){

	        return jwtService.extractEmail(token);

	    }
}
