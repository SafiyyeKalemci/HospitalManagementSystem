package com.example.hospitalsystem.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hospitalsystem.Entity.Clinic;
import com.example.hospitalsystem.Entity.Doctor;
import com.example.hospitalsystem.Repository.ClinicRepository;
import com.example.hospitalsystem.Repository.DoctorRepository;

@Service
public class DoctorService {

	@Autowired
	DoctorRepository docRep;
	
	@Autowired
	ClinicRepository clicRep;
	
	public List<Doctor> getDoctors (){
		return docRep.findAll();
	}

	public Optional<Doctor> getDoctorById(Long id){
		return docRep.findById(id);
	}
	
	public Optional<Doctor> findDoctorByNameAndSurname (String name, String surname){
		return docRep.findByNameAndSurname(name, surname);
	}
	
	public List<Doctor> findDoctorByClinicId(Long clinicId){
		return docRep.findByClinicId(clinicId);
	}
	
	public void saveDoctorWithClinic (Long clinicId,  String name, String surname) {
	    Clinic clinic = clicRep.findById(clinicId).get();
	    Doctor doctor = new Doctor();
	    doctor.setName(name);
	    doctor.setSurname(surname);
	    doctor.setClinic(clinic);

	    docRep.save(doctor);
	}
	
	public String deleteDoctor (Long id) {
		docRep.deleteById(id);
		return "Doctor deleted";
	}
	
	public void updateDoctor(Long id, Doctor doctor, Long clinicId) {
		Doctor existingDoctor = docRep.findById(id).get();
		 Clinic clinic = clicRep.findById(clinicId).get();

		existingDoctor.setName(doctor.getName());
		existingDoctor.setSurname(doctor.getSurname());
		existingDoctor.setClinic(clinic);

		docRep.save(existingDoctor);
	}
}
