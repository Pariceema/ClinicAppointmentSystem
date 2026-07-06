package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.AppointmentRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.AppointmentResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository.PatientRepository;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository.doctorRepository;


public interface AppointmentService {
	

	AppointmentResponseDTO addAppointment(AppointmentRequestDTO requestDTO);

    List<AppointmentResponseDTO> getAllAppointments();

    AppointmentResponseDTO getAppointmentById(Long appointmentId);

    AppointmentResponseDTO updateAppointment(Long appointmentId,
                                             AppointmentRequestDTO requestDTO);

    String deleteAppointment(Long appointmentId);
}
