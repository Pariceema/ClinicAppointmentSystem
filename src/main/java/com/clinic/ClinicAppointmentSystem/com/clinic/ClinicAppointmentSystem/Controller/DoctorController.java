package com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.DoctorRequestDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.DTO.DoctorResponseDTO;
import com.clinic.ClinicAppointmentSystem.com.clinic.ClinicAppointmentSystem.service.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping
    public DoctorResponseDTO addDoctor(@Valid @RequestBody DoctorRequestDTO requestDTO) {
        return doctorService.addDoctor(requestDTO);
    }
    
    
   /* public List<DoctorResponseDTO> getAllDoctors() {
        return doctorService.getAllDoctors();
    }*/
    @GetMapping
    public List<DoctorResponseDTO> getAllDoctors() {
        return doctorService.getAllDoctors();
    }
    
   /* @GetMapping("/{doctorId}")
    public Optional<Doctor> getDoctorById(@PathVariable Long doctorId){
    	return doctorService.getDoctorById(doctorId);
    }*/
    
    /*@GetMapping("/{doctorId}")
    public Doctor getDoctorById(@PathVariable Long doctorId) {
        return doctorService.getDoctorById(doctorId);
    }*/
    @GetMapping("/{doctorId}")
    public DoctorResponseDTO getDoctorById(@PathVariable Long doctorId) {
        return doctorService.getDoctorById(doctorId);
    }
    
//    @PutMapping("/{doctorId}")
//    public Doctor updateDoctor(@PathVariable Long doctorId,
//    							@RequestBody Doctor doctor) {
//    	return doctorService.updateDoctor(doctorId, doctor);
//    }
//    
    
    @PutMapping("/{doctorId}")
    public DoctorResponseDTO updateDoctor(@PathVariable Long doctorId,
                                          @Valid @RequestBody DoctorRequestDTO requestDTO) {

        return doctorService.updateDoctor(doctorId, requestDTO);
    }
    @DeleteMapping("/{doctorId}")
    public String deleteDoctor(@PathVariable Long doctorId) {
        return doctorService.deleteDoctor(doctorId);
    }
    
    @GetMapping("/page")
    public Page<DoctorResponseDTO> getDoctorsWithPagination(@RequestParam(defaultValue = "0") int page,@RequestParam(defaultValue = "5") int size) {
    	return doctorService.getDoctorsWithPagination(page, size);

    }
    
    @GetMapping("/sort/name")
    public List<DoctorResponseDTO> getDoctorsSortedByName() {
        return doctorService.getDoctorsSortedByName();
    }
    
    @GetMapping("/sort/name-desc")
    public List<DoctorResponseDTO> getDoctorsSortedByNameDesc(){
    	return doctorService.getDoctorsSortedByNameDesc();
    }
    
    @GetMapping("/page-sort")
    public Page<DoctorResponseDTO> getDoctorsWithPaginationAndSorting(

            @RequestParam(defaultValue = "0") int page,

            @RequestParam(defaultValue = "5") int size) {

        return doctorService.getDoctorsWithPaginationAndSorting(page, size);

    }
    
    
    //searching
    @GetMapping("/search/name")
    public List<DoctorResponseDTO> searchDoctorByName(
            @RequestParam String doctorName) {

        return doctorService.searchDoctorByName(doctorName);
    }
    
    @GetMapping("/search/specialization")
    public List<DoctorResponseDTO> searchDoctorBySpecialization(
            @RequestParam String specialization) {

        return doctorService.searchDoctorBySpecialization(specialization);
    }
    
    //partial searching
    @GetMapping("/search")
    public List<DoctorResponseDTO> searchDoctor(@RequestParam String doctorName){
        return doctorService.searchDoctorByNameContaining(doctorName);

    }
    
    //Query
    @GetMapping("/query")
    public List<DoctorResponseDTO> getDoctorByQuery(@RequestParam String specialization){
    	return doctorService.getDoctorsBySpecialization(specialization);
    }
    
    @GetMapping("/count")
    public Long countDoctors(@RequestParam String specialization){
        return doctorService.countDoctors(specialization);

    }
}
