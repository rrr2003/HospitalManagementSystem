package com.example.HospitalManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.HospitalManagementSystem.models.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor,Long> {
	

}
