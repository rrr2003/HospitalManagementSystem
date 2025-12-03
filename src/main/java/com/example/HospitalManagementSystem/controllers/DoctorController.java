package com.example.HospitalManagementSystem.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.HospitalManagementSystem.models.Doctor;
import com.example.HospitalManagementSystem.service.DoctorService;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
	@Autowired
	DoctorService doctorService;
	
	@GetMapping
	public List<Doctor> getAllDoctors(){
		System.out.println("Fetching all the doctors");
		return doctorService.getAllDoctors();
	}
	@PostMapping
	public Doctor createDoctor(@RequestBody Doctor doctor) {
		System.out.println("Creating patients");
		return doctorService.createDoctor(doctor);
	}
	@GetMapping("/{id}")
	public Doctor getDoctorById(@PathVariable Long id) {
		System.out.println("Fetching doctors by ids");
		return doctorService.getDoctorById(id);
	}
	@DeleteMapping("/{id}")
	public void deleteDoctor(@PathVariable Long id) {
		doctorService.deleteDoctor(id);
	}
	@PutMapping("/{id}")
    public void updateDoctor(@PathVariable Long id,@RequestBody Doctor doctor) {
		doctorService.updateDoctor(id, doctor);
	}

}
