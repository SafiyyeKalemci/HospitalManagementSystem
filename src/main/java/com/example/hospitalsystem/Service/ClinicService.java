package com.example.hospitalsystem.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hospitalsystem.Entity.Clinic;
import com.example.hospitalsystem.Entity.Doctor;
import com.example.hospitalsystem.Repository.ClinicRepository;
import com.example.hospitalsystem.Repository.DoctorRepository;

import jakarta.transaction.Transactional;

@Service
public class ClinicService {

	@Autowired
	ClinicRepository clicRep;
	
	@Autowired
	DoctorRepository docRep;
	
	public List<Clinic> getClinics(){
		return clicRep.findAll();
	}
	
	public Optional<Clinic> getClinicById(Long id){
		return clicRep.findById(id);
	}
	
	public Optional<Clinic > findClinicByName (String name){
		return clicRep.findByName(name);
	}
	
	public String saveClinic (Clinic clinic) {
		clicRep.save(clinic);
		return "Clinic saved";
	}
	
	public String deleteClinic (Long id) {
		clicRep.deleteById(id);
		return "Clinic deleted";
	}
	
	public void updateClinic(Long id, Clinic clinic) {
		Clinic existingClinic = clicRep.findById(id).get();
		
		existingClinic.setName(clinic.getName());
		existingClinic.setLocation(clinic.getLocation());
		existingClinic.setDoctors(clinic.getDoctors());
		
		clicRep.save(existingClinic);
	}
	
	@Transactional
	public void addDoctorToClinic(Long clinicId, Long doctorId) {
	    Clinic clinic = clicRep.findById(clinicId).get();
	    Doctor doctor = docRep.findById(doctorId).get();
	    doctor.setClinic(clinic);
	} 
	
	@Transactional
	public void removeDoctorFromClinic(Long doctorId) {
	    Doctor doctor = docRep.findById(doctorId).get();
	    doctor.setClinic(null);
	}
}
