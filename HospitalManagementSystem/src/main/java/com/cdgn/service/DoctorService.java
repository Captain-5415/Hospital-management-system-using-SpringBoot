package com.cdgn.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cdgn.exception.InvalidDoctorException;
import com.cdgn.model.Doctor;
import com.cdgn.repository.DoctorRepository;

@Service
public class DoctorService {
	@Autowired
	private DoctorRepository doctorRepo;

	public Doctor saveDoctor(Doctor doctor) {
		return doctorRepo.save(doctor);
	}

	public Doctor findById(Integer id) {
		return doctorRepo.findById(id).orElseThrow(()-> new InvalidDoctorException("Invalid Doctor..."));
	}

	public List<Doctor> findAll() {
		return doctorRepo.findAll();
	}

	public Doctor updateDoctor(Doctor doctor, Integer id) {
		Doctor doctor1 = doctorRepo.findById(id).orElseThrow(()-> new InvalidDoctorException("Invalid Doctor..."));
		doctor1.setName(doctor.getName());
		doctor1.setEmail(doctor.getEmail());
		doctor1.setAge(doctor.getAge());
		doctor1.setGender(doctor.getGender());
		doctor1.setMobileno(doctor.getMobileno());
		doctor1.setSpecialization(doctor.getSpecialization());
		return doctorRepo.save(doctor1);
	}
	

	public void deleteDoctor(Integer id) {
		if(doctorRepo.existsById(id)) {
			doctorRepo.deleteById(id);
		}
		else {
			throw new InvalidDoctorException("Invalid Doctor...");
		}
	}
}
