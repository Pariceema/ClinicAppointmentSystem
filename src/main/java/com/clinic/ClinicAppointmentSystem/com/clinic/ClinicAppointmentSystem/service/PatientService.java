package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.PatientRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.PatientResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity.Patient;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Exception.PatientNotFoundException;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository.PatientRepository;

@Service
public class PatientService {

	@Autowired
	private PatientRepository patientRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	public PatientResponseDTO addPatient(PatientRequestDTO requestDTO) {
		Patient patient=modelMapper.map(requestDTO, Patient.class);
		Patient savedPatient=patientRepository.save(patient);
		return modelMapper.map(savedPatient, PatientResponseDTO.class);	
	}
	
	public List<PatientResponseDTO> getAllPatients(){
		List<Patient> patients=patientRepository.findAll();
		return patients.stream()
				.map(patient->modelMapper.map(patient, PatientResponseDTO.class))
				.toList();
	}
	
	public PatientResponseDTO getPatientById(Long patientId) {
		Patient patient=patientRepository.findById(patientId)
				.orElseThrow(()->new PatientNotFoundException(
						"Patient not found with ID: "+patientId));
		return modelMapper.map(patient, PatientResponseDTO.class);
	}
	
	public PatientResponseDTO updatePatient(Long patientId,PatientRequestDTO requestDTO) {
		Patient patient=patientRepository.findById(patientId)
				.orElseThrow(()->new PatientNotFoundException(
						"Patient not found with ID: "+patientId));
		patient.setPatientName(requestDTO.getPatientName());
		patient.setAge(requestDTO.getAge());
		patient.setGender(requestDTO.getGender());
		patient.setEmail(requestDTO.getEmail());
		patient.setPhoneNumber(requestDTO.getPhoneNumber());
		patient.setAddress(requestDTO.getAddress());
		patient.setBloodGroup(requestDTO.getBloodGroup());
		Patient updatedPatient=patientRepository.save(patient);
		return modelMapper.map(updatedPatient, PatientResponseDTO.class);
		
	}
	
	public String deletePatient(Long patientId) {

	    Patient patient = patientRepository.findById(patientId)
	            .orElseThrow(() -> new PatientNotFoundException(
	                    "Patient not found with ID: " + patientId));

	    patientRepository.delete(patient);

	    return "Patient deleted successfully";
	}
}
