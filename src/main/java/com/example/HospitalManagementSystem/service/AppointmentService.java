package com.example.HospitalManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import com.example.HospitalManagementSystem.models.Appointment;
import com.example.HospitalManagementSystem.repository.AppointmentRepository;

@Service
public class AppointmentService {
	
	@Autowired
	AppointmentRepository appointmentRepo;
	
	private static final Logger logger=LoggerFactory.getLogger(AppointmentService.class);
	
	public List<Appointment> getAllAppointments(){
		try {
			System.out.println("Can get all appointments here");
			return appointmentRepo.findAll();
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			logger.error("An error occured while fetching all appointments:{}",e.getMessage(),e);
			return null;
		}
	}
	public Appointment createAppointment(Appointment appointment) {
		try {
			System.out.println("Can create new appointments here");
			appointmentRepo.save(appointment);
			return appointment;
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			logger.error("An error occured while creating new appointments:{}",appointment,e.getMessage(),e);
			return null;
		}
	}
	public Appointment getAppointmentById(Long id) {
		try {
			System.out.println("Can get appointment by specific Id here");
			Optional<Appointment> appointment= appointmentRepo.findById(id);
			return appointment.orElse(null);
			
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			return null;
		}
	}
	public void deleteAppointment(Long id) {
		try {
			System.out.println("Can delete appointment by specific Id here");
			logger.info("Deleting an appointment with particular Id: {}",id);
			 appointmentRepo.deleteById(id);
			
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			logger.error("An error occured while deleting any appointment by their id{}:{}",id,e.getMessage(),e);
			
		}
	}
	public Appointment updateAppointment(@PathVariable Long id, Appointment updatedAppointment) {
		try {
			System.out.println("Here we can update appointment status ");
			Optional<Appointment>existingAppointment=appointmentRepo.findById(id);
			if(existingAppointment.isPresent()) {
				Appointment a=existingAppointment.get();
				a.setPatientId(updatedAppointment.getPatientId());
				a.setDoctorId(updatedAppointment.getDoctorId());
				a.setDate(updatedAppointment.getDate());
				
				Appointment savedAppointment =appointmentRepo.save(a);
	            return savedAppointment;
			}
			else {
				logger.error("Appointment with ID {} not found",id);
			}
			return null;
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
		}
		return updatedAppointment;
	}
	

}
