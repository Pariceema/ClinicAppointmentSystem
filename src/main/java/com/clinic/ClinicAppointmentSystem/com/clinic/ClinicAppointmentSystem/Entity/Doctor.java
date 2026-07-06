package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name="doctors")
public class Doctor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long doctorId;
	
	@NotBlank(message = "Doctor name is required")
	private String doctorName;
	
	@NotBlank(message = "Specialization is required")
	private String specialization;
	
	@NotBlank(message = "Email is required")
	@Email(message = "Enter valid email")
	private String email;
	
	@NotBlank(message = "Phone number is required")
	private String phoneNumber;
	
	@Min(value = 0, message = "Experience cannot be negative")
	private int experience;
	
	@OneToMany(mappedBy = "doctor")
	private List<Appointment> appointments;
	/*@JsonManagedReference
	@OneToMany(mappedBy = "doctor",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<Appointmnet> appointments;*/

	public List<Appointment> getAppointments() {
	    return appointments;
	}

	public void setAppointments(List<Appointment> appointments) {
	    this.appointments = appointments;
	}
	public long getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(long doctorId) {
		this.doctorId = doctorId;
	}

	public String getDoctorName() {
		return doctorName;
	}

	public void setDoctorName(String doctorName) {
		this.doctorName = doctorName;
	}

	public String getSpecialization() {
		return specialization;
	}

	public void setSpecialization(String specialization) {
		this.specialization = specialization;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;	
	}

	public Doctor(long doctorId, String doctorName, String specialization, String email, String phoneNumber,
			int experience) {
		super();
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.specialization = specialization;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.experience = experience;
	}

	public Doctor() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
