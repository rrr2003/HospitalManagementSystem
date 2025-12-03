package com.example.HospitalManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.HospitalManagementSystem.models.Bill;

@Repository
public interface BillRepository extends JpaRepository<Bill,Long> {

}
