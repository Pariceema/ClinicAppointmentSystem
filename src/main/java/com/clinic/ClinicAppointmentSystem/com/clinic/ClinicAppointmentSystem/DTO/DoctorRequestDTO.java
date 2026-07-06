package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class DoctorRequestDTO {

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

	public DoctorRequestDTO(@NotBlank(message = "Doctor name is required") String doctorName,
			@NotBlank(message = "Specialization is required") String specialization,
			@NotBlank(message = "Email is required") @Email(message = "Enter valid email") String email,
			@NotBlank(message = "Phone number is required") String phoneNumber,
			@Min(value = 0, message = "Experience cannot be negative") int experience) {
		super();
		this.doctorName = doctorName;
		this.specialization = specialization;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.experience = experience;
	}

    

}
