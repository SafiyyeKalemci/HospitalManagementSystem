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

import com.example.hospitalsystem.Entity.Clinic;
import com.example.hospitalsystem.Service.ClinicService;

@RestController
@RequestMapping("clinics")
public class ClinicController {
	@Autowired
	ClinicService clicSer;
	
	@GetMapping
	public List<Clinic> getClinics(){
		return clicSer.getClinics();
	}
	
	@GetMapping("{id}")
	public Optional<Clinic> getClinicById(@PathVariable Long id){
		return clicSer.getClinicById(id);
	}
	
	@GetMapping("search/{name}")
	public Optional<Clinic > findClinicByName (@PathVariable String name){
		return clicSer.findClinicByName(name);
	}
	
	@PostMapping("save")
	public String saveClinic (@RequestBody Clinic clinic) {
		clicSer.saveClinic(clinic);
		return "Clinic saved!";
	}
	
	@DeleteMapping("{id}")
	public String deleteClinic (@PathVariable Long id) {
		clicSer.deleteClinic(id);
		return "Clinic deleted!";
	}
	
	@PostMapping("update/{id}")
	public String updateClinic(@PathVariable Long id,@RequestBody Clinic clinic) {
		clicSer.updateClinic(id, clinic);
		return "Clinic updated!";
	}
	
	@PostMapping("{clinicId}/doctors/{doctorId}")
	public String addDoctorToClinic(@PathVariable Long clinicId,@PathVariable Long doctorId) {
		clicSer.addDoctorToClinic(clinicId, doctorId);
		return "Doctor added!";
	}
	
	@DeleteMapping("doctors/{doctorId}")
	public String removeDoctorFromClinic(@PathVariable Long doctorId) {
		clicSer.removeDoctorFromClinic(doctorId);
		return "Doctor removed from clinic!";
	}
}
