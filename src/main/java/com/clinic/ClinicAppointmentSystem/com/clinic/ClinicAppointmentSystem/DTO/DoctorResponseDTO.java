package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO;

public class DoctorResponseDTO {

	private Long doctorId;
    private String doctorName;
    private String specialization;
    private String email;
    private String phoneNumber;
    private int experience;
	public Long getDoctorId() {
		return doctorId;
	}
	public void setDoctorId(Long doctorId) {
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
	public DoctorResponseDTO(Long doctorId, String doctorName, String specialization, String email, String phoneNumber,
			int experience) {
		super();
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.specialization = specialization;
		this.email = email;
		this.phoneNumber = phoneNumber;
		this.experience = experience;
	}
	public DoctorResponseDTO() {
		// TODO Auto-generated constructor stub
	}
    
    
}
