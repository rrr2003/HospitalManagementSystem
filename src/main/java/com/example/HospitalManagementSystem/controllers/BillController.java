package com.example.HospitalManagementSystem.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.HospitalManagementSystem.models.Bill;


@RestController
@RequestMapping("/api/v1/bill")
public class BillController {
	
	@GetMapping            //Retrieves a list of all bills
	public List<Bill> getAllBills(){
		System.out.println("Fetching all the bills");
		return null;
	}
	@PostMapping           //Creates a new bill record
	public Bill createBill(@RequestBody Bill bill) {
		System.out.println("Creating bills");
		return bill;
	}
	@GetMapping("/{id}")    //Retrieves a specific bill's details by its ID
	public Bill getBillById(@PathVariable Long id) {
		System.out.println("Fatching bills by ids");
		return null;
	}
	@DeleteMapping("/{id}") // Deletes a specific bill's record by its ID
	public void deleteBill(@PathVariable Long id) {
		
	}
	@PutMapping("/{id}")    //Updates an existing bill's details by its ID
    public void updateBill(@PathVariable Long id,@RequestBody Bill bill) {
		
	}

}
