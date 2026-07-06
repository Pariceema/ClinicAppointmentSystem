package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.AppointmentRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.AppointmentResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.service.AppointmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/appointments")
public class AppointmentController {

	@Autowired
	private AppointmentService appointmentService;
	
	@PostMapping
    public AppointmentResponseDTO addAppointment(@Valid @RequestBody AppointmentRequestDTO requestDTO) {

        return appointmentService.addAppointment(requestDTO);
    }

    @GetMapping
    public List<AppointmentResponseDTO> getAllAppointments() {

        return appointmentService.getAllAppointments();
    }

    @GetMapping("/{appointmentId}")
    public AppointmentResponseDTO getAppointmentById(@PathVariable Long appointmentId) {

        return appointmentService.getAppointmentById(appointmentId);
    }

    @PutMapping("/{appointmentId}")
    public AppointmentResponseDTO updateAppointment(
            @PathVariable Long appointmentId,
            @Valid @RequestBody AppointmentRequestDTO requestDTO) {

        return appointmentService.updateAppointment(appointmentId, requestDTO);
    }

    @DeleteMapping("/{appointmentId}")
    public String deleteAppointment(@PathVariable Long appointmentId) {

        return appointmentService.deleteAppointment(appointmentId);
    }
}
