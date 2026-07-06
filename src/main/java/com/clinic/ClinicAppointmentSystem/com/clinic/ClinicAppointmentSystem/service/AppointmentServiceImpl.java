package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.util.ReactiveWrappers.ReactiveLibrary;
import org.springframework.stereotype.Service;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.AppointmentRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.AppointmentResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity.Appointment;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity.Doctor;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity.Patient;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Exception.AppointmentNotFoundException;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository.AppointmentRepository;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository.PatientRepository;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository.doctorRepository;

@Service
public class AppointmentServiceImpl implements AppointmentService{

	@Autowired
	private AppointmentRepository appointmentRepository;

	  @Autowired
	    private doctorRepository DoctorRepository;

	    @Autowired
	    private PatientRepository patientRepository;
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public AppointmentResponseDTO addAppointment(AppointmentRequestDTO requestDTO) {

	    // Doctor fetch
	    Doctor doctor = DoctorRepository.findById(requestDTO.getDoctorId())
	            .orElseThrow(() -> new AppointmentNotFoundException("Doctor not found"));

	    // Patient fetch
	    Patient patient = patientRepository.findById(requestDTO.getPatientId())
	            .orElseThrow(() -> new AppointmentNotFoundException("Patient not found"));

	    Appointment appointment = new Appointment();

	    // Relationship set
	    appointment.setAppointmentDate(requestDTO.getAppointmentDate());
	    appointment.setAppointmentTime(requestDTO.getAppointmentTime());
	    appointment.setStatus(requestDTO.getStatus());
	    
	    appointment.setDoctor(doctor);
	    appointment.setPatient(patient);
	    // Save
	    Appointment savedAppointment = appointmentRepository.save(appointment);

	    // Entity -> DTO
	    return modelMapper.map(savedAppointment, AppointmentResponseDTO.class);
	}
	
	@Override
	public List<AppointmentResponseDTO> getAllAppointments() {

	    List<Appointment> appointments = appointmentRepository.findAll();

	    return appointments.stream()
	            .map(appointment -> modelMapper.map(appointment, AppointmentResponseDTO.class))
	            .toList();
	}

	@Override
	public AppointmentResponseDTO getAppointmentById(Long appointmentId) {

	    Appointment appointment = appointmentRepository.findById(appointmentId)
	            .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found"));

	    return modelMapper.map(appointment, AppointmentResponseDTO.class);
	}

	@Override
	public AppointmentResponseDTO updateAppointment(Long appointmentId, AppointmentRequestDTO requestDTO) {

	    Appointment appointment = appointmentRepository.findById(appointmentId)
	            .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found"));

	    Doctor doctor = DoctorRepository.findById(requestDTO.getDoctorId())
	            .orElseThrow(() -> new AppointmentNotFoundException("Doctor not found"));

	    Patient patient = patientRepository.findById(requestDTO.getPatientId())
	            .orElseThrow(() -> new AppointmentNotFoundException("Patient not found"));

	    appointment.setAppointmentDate(requestDTO.getAppointmentDate());
	    appointment.setAppointmentTime(requestDTO.getAppointmentTime());
	    appointment.setStatus(requestDTO.getStatus());
	    appointment.setDoctor(doctor);
	    appointment.setPatient(patient);

	    Appointment updatedAppointment = appointmentRepository.save(appointment);

	    return modelMapper.map(updatedAppointment, AppointmentResponseDTO.class);
	}

	@Override
	public String deleteAppointment(Long appointmentId) {

	    Appointment appointment = appointmentRepository.findById(appointmentId)
	            .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found"));

	    appointmentRepository.delete(appointment);

	    return "Appointment deleted successfully";
	}
	
}
