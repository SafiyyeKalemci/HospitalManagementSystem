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

import com.example.hospitalsystem.Dto.DoctorDto;
import com.example.hospitalsystem.Entity.Doctor;
import com.example.hospitalsystem.Service.DoctorService;

@RestController
@RequestMapping("doctors")
public class DoctorController {

	@Autowired
	DoctorService docSer;
	
	@GetMapping
	public List<Doctor> getDoctors (){
		return docSer.getDoctors();
	}
	
	@GetMapping("{id}")
	public Optional<Doctor> getDoctorById(@PathVariable Long id){
		return docSer.getDoctorById(id);
	}
	
	@GetMapping("search/{name}/{surname}")
	public Optional<Doctor> findDoctorByNameAndSurname (@PathVariable String name, @PathVariable String surname){
		return docSer.findDoctorByNameAndSurname(name, surname);
	}
	
	@GetMapping("/clinic/{clinicId}")
	public List<Doctor> findDoctorByClinicId(@PathVariable Long clinicId){
		return docSer.findDoctorByClinicId(clinicId);
	}
	
	@PostMapping("save")
	public String saveDoctor(@RequestBody DoctorDto request) {
	    docSer.saveDoctorWithClinic(
	        request.getClinicId(),
	        request.getName(),
	        request.getSurname()
	    );
	    return "Doctor saved!";
	}
	
	@DeleteMapping("{id}")
	public String deleteDoctor (@PathVariable Long id) {
		docSer.deleteDoctor(id);
		return "Doctor deleted!";
	}
	
	@PostMapping("update/{id}/{clinicId}")
	public String updateDoctor(@PathVariable Long id,@PathVariable Long clinicId, @RequestBody Doctor doctor) {
		docSer.updateDoctor(id, doctor, clinicId);
		return "Doctor updated!";
	}
}
