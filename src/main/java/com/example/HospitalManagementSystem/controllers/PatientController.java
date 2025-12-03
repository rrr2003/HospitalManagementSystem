package com.example.HospitalManagementSystem.controllers;

//import java.util.List;

import org.springframework.data.domain.Page;  

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.HospitalManagementSystem.models.Patient;
import com.example.HospitalManagementSystem.service.PatientService;

@RestController
@RequestMapping("/api/v1/patients")
public class PatientController {
	
	@Autowired
	private PatientService patientservice;
	
	@GetMapping
	public Page<Patient> getAllPatients(@RequestParam(defaultValue="0") int page,
			                            @RequestParam(defaultValue="2") int size){
		System.out.println("Fetching all the patients");
		return  patientservice.getAllPatients(page,size);
	}
	@PostMapping
	public Patient createPatient(@RequestBody Patient patient) {
		System.out.println("Creating patients");
		return patientservice.createPatient(patient);
	}
	@GetMapping("/{id}")
	public Patient getPatientById(@PathVariable Long id) {
		System.out.println("Fatching patients by ids");
		return patientservice.getPatientById(id);
	}
	@DeleteMapping("/{id}")
	public void deletePatient(@PathVariable Long id) {
		System.out.println("User got deleted successfully");
		patientservice.deletePatient(id);
		
	}
	@PutMapping("/{id}")
    public void updatePatient(@PathVariable Long id, @RequestBody Patient patient) {
		patientservice.updatePatient(id, patient);
	}
	

}
