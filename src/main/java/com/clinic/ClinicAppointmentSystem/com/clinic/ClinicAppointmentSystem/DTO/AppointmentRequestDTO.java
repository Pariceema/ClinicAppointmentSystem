package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO;

import java.time.LocalDate;
import java.time.LocalTime;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.enums.AppointmentStatus;

import jakarta.validation.constraints.NotNull;

public class AppointmentRequestDTO {

	@NotNull(message = "Appointment date is required")
    private LocalDate appointmentDate;

    @NotNull(message = "Appointment time is required")
    private LocalTime appointmentTime;

    @NotNull(message = "Status is required")
    private AppointmentStatus status;

    private Long doctorId;

    private Long patientId;
    
    public AppointmentRequestDTO() {
    }
    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }
}
