package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.enums.UserRole;

public class UserResponseDTO {

	
	 	private Long userId;
	    private String username;
	    private String email;
	    private UserRole role;
	    
	    //password is not allowed in response dto

	    
		public Long getUserId() {
			return userId;
		}
		public void setUserId(Long userId) {
			this.userId = userId;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public UserRole getRole() {
			return role;
		}
		public void setRole(UserRole role) {
			this.role = role;
		}
	    
	    
	    
}
