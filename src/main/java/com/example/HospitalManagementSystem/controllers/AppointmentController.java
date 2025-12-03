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

import com.example.HospitalManagementSystem.models.Appointment;
import com.example.HospitalManagementSystem.service.AppointmentService;


@RestController
@RequestMapping("/api/v1/appointments")
public class AppointmentController {
	
	@Autowired
	AppointmentService appointmentService;
	
	@GetMapping
	public List<Appointment> getAllAppointments(){
		System.out.println("Fetching all the appointments");
		return appointmentService.getAllAppointments();
	}
	@PostMapping
	public Appointment createAppointment(@RequestBody Appointment appointment) {
		System.out.println("Creating appointments");
		return appointmentService.createAppointment(appointment);
	}
	@GetMapping("/{id}")
	public Appointment getAppointmentById(@PathVariable Long id) {
		System.out.println("Fatching appointments by ids");
		return appointmentService.getAppointmentById(id);
	}
	@DeleteMapping("/{id}")
	public void deleteAppointment(@PathVariable Long id) {
		appointmentService.deleteAppointment(id);
	}
	@PutMapping("/{id}")
    public void updateAppointment(@PathVariable Long id,@RequestBody Appointment appointment) {
		appointmentService.updateAppointment(id, appointment);
	}

}
