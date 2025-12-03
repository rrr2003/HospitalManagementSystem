package com.example.HospitalManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.HospitalManagementSystem.models.Doctor;
import com.example.HospitalManagementSystem.repository.DoctorRepository;

@Service
public class DoctorService {
	@Autowired
	DoctorRepository DoctorRepo;
	
	private static final Logger logger=LoggerFactory.getLogger(DoctorService.class);
	
	public List<Doctor> getAllDoctors(){
		try {
			System.out.println("We are into DoctorService");
			return DoctorRepo.findAll();
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			logger.error("An error occured while fetching all doctors:{}",e.getMessage(),e);
			return null;
		}
	}
	public Doctor createDoctor( Doctor doctor) {
		try {
			System.out.println("For creating doctor-profile");
			DoctorRepo.save(doctor);
			return doctor;
		}
		catch(Exception e) {
			System.out.println("Error message is:"+e.getMessage());
			logger.error("An error occured while creating new doctors:{}",doctor,e.getMessage(),e);
			return null;
		}
	}
	public Doctor getDoctorById(Long id) {
		try {
			System.out.println("For getting doctors specifically when calling by Id");
			Optional<Doctor> doctor= DoctorRepo.findById(id);
			return doctor.orElse(null);
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			return null;
		}
	}
	public void deleteDoctor(Long id) {
		try {
			System.out.println("For deleting doctor entry");
			logger.info("Deleting patient with particular Id: {}",id);
			 DoctorRepo.deleteById(id);
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			logger.error("An error occured while deleting any doctor by their id{}:{}",id,e.getMessage(),e);
	}
	}
		public Doctor updateDoctor(Long id,Doctor updatedDoctor) {
			try {
				Optional<Doctor>existingDoctor=DoctorRepo.findById(id);
				if(existingDoctor.isPresent()) {
					Doctor d=existingDoctor.get();
					d.setName(updatedDoctor.getName());
					d.setSpeciality(updatedDoctor.getSpeciality());
					d.setDate(updatedDoctor.getDate());
					d.setPhoneNo(updatedDoctor.getPhoneNo());
					Doctor savedDoctor =DoctorRepo.save(d);
		            return savedDoctor; 
				}
				else {
					logger.error("Doctor with ID {} not found",id);
				}
				return null;
				
			}
			catch(Exception e) {
				System.out.println("Error message:"+e.getMessage());
				logger.error("An error occured while updating patient details by Id {}:{}",id,e.getMessage(),e);
			}
			return updatedDoctor;
		}
	
}

