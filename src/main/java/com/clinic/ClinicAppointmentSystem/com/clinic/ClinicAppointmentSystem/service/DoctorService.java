package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.print.Doc;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.DoctorRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.DoctorResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Entity.Doctor;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Exception.DoctorNotFoundException;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Repository.doctorRepository;
import com.fasterxml.jackson.databind.DatabindContext;


@Service
public class DoctorService {

	@Autowired
	private doctorRepository doctorRepository;
	
	@Autowired
	private ModelMapper modelMapper;
	
	public Doctor addDoctor(Doctor doctor) {
		return doctorRepository.save(doctor);
	}
	
	/*public List<Doctor> getAllDoctors(){
		return doctorRepository.findAll();
	}*/

	/*public Optional<Doctor> getDoctorById(Long doctorId){
		return doctorRepository.findById(doctorId);
	}*/
	
	/*public Doctor getDoctorById(Long doctorId) {
		return doctorRepository.findById(doctorId)
				.orElseThrow(()-> new DoctorNotFoundException("Doctor not found with id: "+doctorId));
	}*/
	public DoctorResponseDTO getDoctorById(Long doctorId) {

	    Doctor doctor = doctorRepository.findById(doctorId)
	            .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with ID: " + doctorId));

	    return modelMapper.map(doctor, DoctorResponseDTO.class);
	}
	
	public DoctorResponseDTO updateDoctor(Long doctorId, DoctorRequestDTO requestDTO) {

	    Doctor doctor = doctorRepository.findById(doctorId)
	            .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with ID: " + doctorId));

	    doctor.setDoctorName(requestDTO.getDoctorName());
	    doctor.setSpecialization(requestDTO.getSpecialization());
	    doctor.setEmail(requestDTO.getEmail());
	    doctor.setPhoneNumber(requestDTO.getPhoneNumber());
	    doctor.setExperience(requestDTO.getExperience());

	    Doctor updatedDoctor = doctorRepository.save(doctor);

	    return modelMapper.map(updatedDoctor, DoctorResponseDTO.class);
	}
	
	public String deleteDoctor(Long doctorId) {

	    Doctor doctor = doctorRepository.findById(doctorId)
	            .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with ID: " + doctorId));

	    doctorRepository.delete(doctor);

	    return "Doctor deleted successfully";
	}
	/*public String deleteDoctor(Long doctorId) {
		
		if(doctorRepository.existsById(doctorId)) {
			doctorRepository.deleteById(doctorId);
			return "Doctor deleted succesfully";
		}
		return "Doctor not found";
	}*/
	
	/*public DoctorResponseDTO addDoctor(DoctorRequestDTO requestDTO) {
		
		Doctor doctor=new Doctor();
		
		doctor.setDoctorName(requestDTO.getDoctorName());
		doctor.setSpecialization(requestDTO.getSpecialization());
	    doctor.setEmail(requestDTO.getEmail());
	    doctor.setPhoneNumber(requestDTO.getPhoneNumber());
	    doctor.setExperience(requestDTO.getExperience());

	    Doctor savedDoctor = doctorRepository.save(doctor);

	    DoctorResponseDTO responseDTO = new DoctorResponseDTO();

	    responseDTO.setDoctorId(savedDoctor.getDoctorId());
	    responseDTO.setDoctorName(savedDoctor.getDoctorName());
	    responseDTO.setSpecialization(savedDoctor.getSpecialization());
	    responseDTO.setEmail(savedDoctor.getEmail());
	    responseDTO.setPhoneNumber(savedDoctor.getPhoneNumber());
	    responseDTO.setExperience(savedDoctor.getExperience());

	    return responseDTO;

	}*/
	/*public List<DoctorResponseDTO> getAllDoctors() {

	    List<Doctor> doctors = doctorRepository.findAll();

	    List<DoctorResponseDTO> responseList = new ArrayList<>();

	    for (Doctor doctor : doctors) {

	        DoctorResponseDTO responseDTO = new DoctorResponseDTO();

	        responseDTO.setDoctorId(doctor.getDoctorId());
	        responseDTO.setDoctorName(doctor.getDoctorName());
	        responseDTO.setSpecialization(doctor.getSpecialization());
	        responseDTO.setEmail(doctor.getEmail());
	        responseDTO.setPhoneNumber(doctor.getPhoneNumber());
	        responseDTO.setExperience(doctor.getExperience());

	        responseList.add(responseDTO);
	    }

	    return responseList;
	}*/
	
	public DoctorResponseDTO addDoctor(DoctorRequestDTO requestDTO) {
		Doctor doctor=modelMapper.map(requestDTO, Doctor.class);
		Doctor savedDoctor = doctorRepository.save(doctor);
		return modelMapper.map(savedDoctor, DoctorResponseDTO.class);
	}
	
	public List<DoctorResponseDTO> getAllDoctors() {
	    List<Doctor> doctors = doctorRepository.findAll();
	    return doctors.stream()
	            .map(doctor -> modelMapper.map(doctor, DoctorResponseDTO.class))
	            .toList();
	}
	
	//Pagination
	public Page<DoctorResponseDTO> getDoctorsWithPagination(int page, int size) {

	    Pageable pageable = PageRequest.of(page, size);

	    Page<Doctor> doctorPage = doctorRepository.findAll(pageable);

	    return doctorPage.map(doctor ->
	            modelMapper.map(doctor, DoctorResponseDTO.class));
	}
	
	
	
	//Sorting
	public List<DoctorResponseDTO> getDoctorsSortedByName() {

	    List<Doctor> doctors = doctorRepository.findAll(
	    		Sort.by("doctorName"));

	    return doctors.stream()
	            .map(doctor -> modelMapper.map(doctor, DoctorResponseDTO.class))
	            .toList();
	}
	public List<DoctorResponseDTO> getDoctorsSortedByNameDesc() {

	    List<Doctor> doctors = doctorRepository.findAll(
	            Sort.by("doctorName").descending());

	    return doctors.stream()
	            .map(doctor -> modelMapper.map(doctor, DoctorResponseDTO.class))
	            .toList();
	}
	
	public Page<DoctorResponseDTO> getDoctorsWithPaginationAndSorting(int page, int size) {

	    Pageable pageable = PageRequest.of(
	            page,
	            size,
	            Sort.by("doctorName").ascending());

	    Page<Doctor> doctorPage = doctorRepository.findAll(pageable);

	    return doctorPage.map(doctor ->
	            modelMapper.map(doctor, DoctorResponseDTO.class));
	}
	
	//searching
	public List<DoctorResponseDTO> searchDoctorByName(String doctorName) {

	    List<Doctor> doctors = doctorRepository.findByDoctorName(doctorName);

	    return doctors.stream()
	            .map(doctor -> modelMapper.map(doctor, DoctorResponseDTO.class))
	            .toList();
	}
	public List<DoctorResponseDTO> searchDoctorBySpecialization(String specialization) {

	    List<Doctor> doctors = doctorRepository.findBySpecialization(specialization);

	    return doctors.stream()
	            .map(doctor -> modelMapper.map(doctor, DoctorResponseDTO.class))
	            .toList();
	}
	
	//Partial searching
	public List<DoctorResponseDTO> searchDoctorByNameContaining(String doctorName){
		List<Doctor> doctors=doctorRepository.findByDoctorNameContainingIgnoreCase(doctorName);
		return doctors.stream()
				.map(doctor-> modelMapper.map(doctor, DoctorResponseDTO.class))
				.toList();
	}
	
	//Query
	public List<DoctorResponseDTO> getDoctorsBySpecialization(String specialization){
		List<Doctor> doctors=doctorRepository.getDoctorsBySpecialization(specialization);
		return doctors.stream()
				.map(doctor-> modelMapper.map(doctor, DoctorResponseDTO.class))
				.toList();
	}
	
	public Long countDoctors(String specialization){
	    return doctorRepository.countDoctorsBySpecialization(specialization);
	}
}
