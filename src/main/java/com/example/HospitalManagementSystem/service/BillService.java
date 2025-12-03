package com.example.HospitalManagementSystem.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.HospitalManagementSystem.models.Bill;

@Service
public class BillService {
	public List<Bill> getAllBills(){
		try {
			System.out.println("We are into BillService");
			return null;
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			return null;
		}
	}
	public Bill createBill(Bill bill) {
		try {
			System.out.println("Creating new Bill here");
			return null;
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			return null;
		}
	}
	public Bill getBillById(Long id) {
	try {
		System.out.println("For getting bill w.r.t particular Id");
		return null;
	}
	catch(Exception e) {
		System.out.println("Error message:"+e.getMessage());
		return null;
	}	

	}
	public void deleteBill(Long id) {
		try {
			System.out.println("For deleting bill w.r.t particular Id");
			
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			
		}	
	}
	public void updateBill(@PathVariable Long id) {
		try {
			System.out.println("For updating bill w.r.t particular Id");
			
		}
		catch(Exception e) {
			System.out.println("Error message:"+e.getMessage());
			
		}
	}
}
