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
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Patient {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long patientId;
	
	@NotBlank(message="Patient name is required")
	private String patientName;
	
	@Min(value=0, message="Age cannot be negative")
	private int age;
	
	@NotBlank(message="Gender is required")
	private String gender;
	
	@NotBlank(message="email is required")
	@Email(message="Enter valid email")
	private String email;
	
	@NotBlank(message = "Phone number is required")
	private String phoneNumber;

	@NotBlank(message = "Address is required")
	private String address;

	@NotBlank(message = "Blood group is required")
	private String bloodGroup;

/*	@JsonManagedReference
	@OneToMany(mappedBy = "patient",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	private List<Appointmnet> appointments;
	*/
	
	@OneToMany(mappedBy = "patient")
	private List<Appointment> appointments;
	
	public List<Appointment> getAppointments() {
	    return appointments;
	}

	public void setAppointments(List<Appointment> appointments) {
	    this.appointments = appointments;
	}
	public Long getPatientId() {
		return patientId;
	}

	
	public void setPatientId(Long patientId) {
		this.patientId = patientId;
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}
	
	public Patient() {
    }
	
}
