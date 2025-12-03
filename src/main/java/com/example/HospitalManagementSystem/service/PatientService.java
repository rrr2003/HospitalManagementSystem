package com.example.HospitalManagementSystem.service;

//import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;  
import org.springframework.data.domain.Pageable;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import com.example.HospitalManagementSystem.models.Patient;
import com.example.HospitalManagementSystem.repository.PatientRepository;

@Service
public class PatientService {
	
	@Autowired
	private PatientRepository patientRepo;
	
	private static final Logger logger=LoggerFactory.getLogger(PatientService.class);
	
	// Pagination has been applied here
	
	public Page<Patient>getAllPatients(int page,int size){
		try {
			System.out.println("into service layer");
			Pageable pageable=PageRequest.of(page, size);
			return patientRepo.findAll(pageable);
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			logger.error("An error occured while fetching all patients:{}",e.getMessage(),e);
			return null;
		}
	}
	
	public Patient getPatientById(Long id) {
		try {
			Optional<Patient> patient=patientRepo.findById(id);
			return patient.orElse(null);
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			logger.error("An error occured while fetching patient by their Id{}:{}",id,e.getMessage(),e);
			return null;
		}
		//return null; //
	}
	
	public Patient createPatient(Patient patient) {
		try {
			patientRepo.save(patient);
			return patient ;
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			logger.error("An error occured while creating new patients:{}",patient,e.getMessage(),e);
			return null;
			
		}
	}
	
	public void deletePatient(Long id) {
		try {
			System.out.println("this will delete the Patient record by particular Id");
			logger.info("Deleting patient with particular Id: {}",id);
			patientRepo.deleteById(id);
		
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			logger.error("An error occured while deleting any patient by their id{}:{}",id,e.getMessage(),e);
		}
	}
	
	
	public Patient updatePatient(Long id,Patient updatedPatient) {
		try {
			Optional<Patient>existingPatient=patientRepo.findById(id);
			if(existingPatient.isPresent()) {
				Patient p=existingPatient.get();
				p.setName(updatedPatient.getName());
				p.setAge(updatedPatient.getAge());
				p.setGender(updatedPatient.getGender());
				Patient savedPatient = patientRepo.save(p);
	            return savedPatient; 
			}
			else {
				logger.error("Patient with ID {} not found",id);
			}
			return null;
			
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			logger.error("An error occured while updating patient details by Id {}:{}",id,e.getMessage(),e);
			return null;
		}
	}

}
