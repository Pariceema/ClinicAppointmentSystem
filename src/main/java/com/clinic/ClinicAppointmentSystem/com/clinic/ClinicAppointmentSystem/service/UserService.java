package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.service;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.LoginRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.LoginResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.UserRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.UserResponseDTO;

public interface UserService {

	UserResponseDTO register(UserRequestDTO requestDTO);
	LoginResponseDTO login(LoginRequestDTO requestDTO);
}
