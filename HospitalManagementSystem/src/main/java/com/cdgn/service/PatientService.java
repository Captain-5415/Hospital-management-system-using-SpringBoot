package com.cdgn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.exception.InvalidDoctorException;
import com.cdgn.exception.InvalidPatientException;
import com.cdgn.model.Patient;
import com.cdgn.repository.PatientRepository;

@Service
public class PatientService {
	@Autowired
	private PatientRepository repository;

	public Patient savePatient(Patient patient) {
		return repository.save(patient);
	}
	
	public Patient findById(Integer id) {
		return repository.findById(id).orElseThrow(()-> new InvalidPatientException("Invalid Patient..."));
	}

	public List<Patient> findAll() {
		return repository.findAll();
	}

	 public Patient updatePatient(Patient patient, Integer id) {
		Patient patient1 = repository.findById(id).orElseThrow(()-> new InvalidPatientException("Invalid Patient..."));
		patient1.setName(patient.getName());
		patient1.setAge(patient.getAge());
		patient1.setGender(patient.getGender());
		patient1.setMobileno(patient.getMobileno());
		patient1.setDisease(patient.getDisease());
		patient1.setFee(patient.getFee());
		patient1.setDoctor(patient.getDoctor());
		return repository.save(patient1);
	}

	 public void deletepatient(Integer id) {
		 if(repository.existsById(id)) {
			 	repository.deleteById(id);
			}
			else {
				throw new InvalidPatientException("Invalid Patient...");
			}
		
	 }
}
