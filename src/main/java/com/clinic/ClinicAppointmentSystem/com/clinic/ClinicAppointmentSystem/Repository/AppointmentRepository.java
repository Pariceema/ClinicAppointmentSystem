package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long>{

}
