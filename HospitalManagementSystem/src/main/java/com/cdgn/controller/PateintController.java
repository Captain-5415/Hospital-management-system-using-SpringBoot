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
import com.cdgn.service.PatientService;

@RestController
@RequestMapping("/patient")
public class PateintController {
	@Autowired
	private PatientService patientService;
	
	@PostMapping
	public ResponseEntity<Patient> savePatient(@RequestBody Patient patient){
		Patient patient1 = patientService.savePatient(patient);
		return new ResponseEntity<Patient>(patient1,HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Patient> findPatientById(@PathVariable Integer id){
		Patient patient = patientService.findById(id);
		return new ResponseEntity<Patient>(patient,HttpStatus.FOUND);
	}
	
	@GetMapping
	public ResponseEntity<List<Patient>> findAllPatients(){
		List<Patient> patients = patientService.findAll();
		return new ResponseEntity<List<Patient>>(patients, HttpStatus.ACCEPTED);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Patient> updateDoctor(@RequestBody Patient patient, @PathVariable Integer id){
		Patient p1 = patientService.updatePatient(patient, id);
		return new ResponseEntity<Patient>(p1,HttpStatus.OK);	
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deletePatient(@PathVariable Integer id){
		patientService.deletepatient(id);
		return new ResponseEntity<String>("Deleted Succesfully...", HttpStatus.FOUND);
	}
	
	
	
}
