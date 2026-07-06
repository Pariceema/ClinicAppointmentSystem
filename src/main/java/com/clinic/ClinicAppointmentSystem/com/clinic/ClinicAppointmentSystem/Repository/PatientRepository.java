package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity.Patient;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>{

}
