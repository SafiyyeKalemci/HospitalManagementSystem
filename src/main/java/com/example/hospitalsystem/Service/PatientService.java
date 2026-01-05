package com.example.hospitalsystem.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hospitalsystem.Entity.Patient;
import com.example.hospitalsystem.Repository.PatientRepository;

@Service
public class PatientService {

	@Autowired
	PatientRepository patRep;
	
	public List<Patient> getPatients(){
		return patRep.findAll();
	}
	
	public Optional<Patient> getPatientById(Long id){
		return patRep.findById(id);
	}
	
	public Optional<Patient> findPatientByTcNum (Long tcNum){
		return patRep.findByTcNum(tcNum);
	}
	
	public String savePatient (Patient pat) {
		patRep.save(pat);
		return "Patient saved";
	}
	
	public String deletePatient (Long id) {
		patRep.deleteById(id);
		return "Patient deleted";
	}
	
	public void updatePatient(Long id, Patient patient) {
		Patient existingPatient = patRep.findById(id).get();

		existingPatient.setName(patient.getName());
		existingPatient.setSurname(patient.getSurname());
		existingPatient.setTcNum(patient.getTcNum());
		existingPatient.setPhone(patient.getPhone());

		patRep.save(existingPatient);
	}
}
