package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.PatientRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.PatientResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.service.PatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/patients")
@Validated
public class PatientController {

	@Autowired
	private PatientService patientService;
	
	@PostMapping
	public PatientResponseDTO addPatient(@Valid @RequestBody PatientRequestDTO requestDTO) {
		return patientService.addPatient(requestDTO);
	}
	
	 @GetMapping
	    public List<PatientResponseDTO> getAllPatients() {
	        return patientService.getAllPatients();
	    }

	    @GetMapping("/{patientId}")
	    public PatientResponseDTO getPatientById(@PathVariable Long patientId) {
	        return patientService.getPatientById(patientId);
	    }

	    @PutMapping("/{patientId}")
	    public PatientResponseDTO updatePatient(@PathVariable Long patientId,
	                                            @Valid @RequestBody PatientRequestDTO requestDTO) {
	        return patientService.updatePatient(patientId, requestDTO);
	    }

	    @DeleteMapping("/{patientId}")
	    public String deletePatient(@PathVariable Long patientId) {
	        return patientService.deletePatient(patientId);
	    }
}
