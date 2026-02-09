package com.cdgn.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestBody;

import com.cdgn.model.Doctor;

@ControllerAdvice
public class HandlingException {
	@ExceptionHandler(InvalidDoctorException.class)
	public ResponseEntity<String> doctorHandling(InvalidDoctorException doctor){
		return new ResponseEntity<String>(doctor.getMessage(),HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(InvalidPatientException.class)
	public ResponseEntity<String> patientHandling(InvalidPatientException patient){
		return new ResponseEntity<String>(patient.getMessage(),HttpStatus.NOT_FOUND);
	}
	
}
