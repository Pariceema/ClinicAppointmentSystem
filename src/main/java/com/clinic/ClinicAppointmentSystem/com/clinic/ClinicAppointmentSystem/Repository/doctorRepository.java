package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity.Doctor;

public interface doctorRepository extends JpaRepository<Doctor, Long>{

	List<Doctor> findByDoctorName(String doctorName);
	List<Doctor> findBySpecialization(String specialization);
	List<Doctor> findByDoctorNameContainingIgnoreCase(String doctorName);
	
	@Query("SELECT d FROM Doctor d WHERE d.specialization = :specialization")
	List<Doctor> getDoctorsBySpecialization(@Param("specialization") String specialization);
	
	@Query("""
			SELECT COUNT(d)
			FROM Doctor d
			WHERE d.specialization = :specialization
			""")
			Long countDoctorsBySpecialization(
			        @Param("specialization") String specialization);
}
