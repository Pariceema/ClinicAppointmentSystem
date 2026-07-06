package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.LoginRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.LoginResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.UserRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.UserResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity.User;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Exception.UserNotFoundException;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository.UserRepository;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.security.JwtService;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JwtService jwtService;
	
	@Override
	public UserResponseDTO register(UserRequestDTO requestDTO) {
		if(userRepository.existsByEmail(requestDTO.getEmail())) {
			throw new UserNotFoundException("Email already exists");
		}
		User user = modelMapper.map(requestDTO, User.class);
		user.setPassword(passwordEncoder.encode(requestDTO.getPassword()));

        User savedUser = userRepository.save(user);

        return modelMapper.map(savedUser, UserResponseDTO.class);
	}

	@Override
	public LoginResponseDTO login(LoginRequestDTO requestDTO) {
	    User user = userRepository.findByEmail(requestDTO.getEmail())
	            .orElseThrow(() -> new UserNotFoundException("User not found"));
	    if (!passwordEncoder.matches(requestDTO.getPassword(), user.getPassword())) {
	        throw new UserNotFoundException("Invalid Password");
	    }

	    LoginResponseDTO response = new LoginResponseDTO();

	    response.setMessage("Login Successful");
	    String token = jwtService.generateToken(user.getEmail());
	    response.setToken(token);
	    return response;
	}

}
