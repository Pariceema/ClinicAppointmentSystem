package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity.User;

public interface UserRepository extends JpaRepository<User, Long>{
	
	Optional<User> findByEmail(String email);
	boolean existsByEmail(String email);

}
