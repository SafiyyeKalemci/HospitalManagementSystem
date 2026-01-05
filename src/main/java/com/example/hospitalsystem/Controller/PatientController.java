package com.example.hospitalsystem.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hospitalsystem.Entity.Patient;
import com.example.hospitalsystem.Service.PatientService;

@RestController
@RequestMapping("patients")
public class PatientController {

	@Autowired
	PatientService patSer;

	@GetMapping
	public List<Patient> getPatients(){
		return patSer.getPatients();
	}
	
	@GetMapping("{id}")
	public Optional<Patient> getPatientById(@PathVariable Long id){
		return patSer.getPatientById(id);
	}
	
	@GetMapping("tc/{tcNum}")
	public Optional<Patient> findPatientByTcNum (@PathVariable Long tcNum){
		return patSer.findPatientByTcNum(tcNum);
	}
	
	@PostMapping("save")
	public String savePatient (@RequestBody Patient pat) {
		patSer.savePatient(pat);
		return "Patient saved!";
	}
	
	@DeleteMapping("{id}")
	public String deletePatient (@PathVariable Long id) {
		patSer.deletePatient(id);
		return "Patient deleted!";
	}
	
	@PostMapping("update/{id}")
	public String updatePatient(@PathVariable Long id,@RequestBody Patient patient) {
		patSer.updatePatient(id, patient);
		return "Patient updated!";
	}
}
