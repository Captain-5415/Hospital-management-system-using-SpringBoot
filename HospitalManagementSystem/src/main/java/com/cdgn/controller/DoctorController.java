package com.cdgn.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cdgn.model.Doctor;
import com.cdgn.model.Patient;
import com.cdgn.service.DoctorService;
import com.cdgn.service.PatientService;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	@Autowired
	private DoctorService doctorService;
	
	@PostMapping
	public ResponseEntity<Doctor> saveDoctor(@RequestBody Doctor doctor){
		Doctor doctor1 = doctorService.saveDoctor(doctor);
		return new ResponseEntity<Doctor>(doctor1,HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Doctor> findDoctorById(@PathVariable Integer id){
		Doctor doctor = doctorService.findById(id);
		return new ResponseEntity<Doctor>(doctor,HttpStatus.FOUND);
	}
	@GetMapping
	public ResponseEntity<List<Doctor>> findAllDoctors(){
		List<Doctor> doctors = doctorService.findAll();
		return new ResponseEntity<List<Doctor>>(doctors, HttpStatus.ACCEPTED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Doctor> updateDoctor(@RequestBody Doctor doctor, @PathVariable Integer id){
		Doctor d1 = doctorService.updateDoctor(doctor, id);
		return new ResponseEntity<Doctor>(d1,HttpStatus.OK);	
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteDoctor(@PathVariable Integer id){
		doctorService.deleteDoctor(id);
		return new ResponseEntity<String>("Deleted Succesfully...", HttpStatus.FOUND);
	}
}
