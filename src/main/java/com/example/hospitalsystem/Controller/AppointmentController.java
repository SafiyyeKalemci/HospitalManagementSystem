package com.example.hospitalsystem.Controller;

import java.time.LocalDateTime;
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

import com.example.hospitalsystem.Entity.Appointment;
import com.example.hospitalsystem.Service.AppointmentService;

@RestController
@RequestMapping("appointments")
public class AppointmentController {

	@Autowired
	AppointmentService appSer;
	
	@GetMapping
	public List<Appointment> getAppointments(){
		return appSer.getAppointments();
	}
	
	@GetMapping("{id}")
	public Optional<Appointment> getAppointmentById (@PathVariable Long id){
		return appSer.getAppointmentById(id);
	}
	
	@GetMapping("doctor/{docId}")
	public List<Appointment> findAppointmentByDoctorId (@PathVariable Long docId){
		return appSer.findAppointmentByDoctorId(docId);
	}
	
	@GetMapping("patient/{patId}")
	public List<Appointment> findAppointmentByPatientId (@PathVariable Long patId){
		return appSer.findAppointmentByPatientId(patId);
	}
	
	@PostMapping ("save/{doctorId}/{patientId}") // appointmentDate formatı: yyyy-MM-dd'T'HH:mm; Örnek: 2025-01-10T14:00
	public String createAppointment(@PathVariable Long doctorId, @PathVariable Long patientId, @RequestBody LocalDateTime appointmentDate) {
		appSer.createAppointment(doctorId, patientId, appointmentDate);
		return "Appointment saved!";  
	}
	
	@DeleteMapping ("{id}")
	public String deleteAppointment(@PathVariable Long id) {
		appSer.deleteAppointment(id);
		return "Appointment deleted!";
	}
	
	@PostMapping("update/{id}")
	public String updateAppointment(@PathVariable Long id, @RequestBody LocalDateTime appointmentDate) {
		appSer.updateAppointment(id, appointmentDate);
		return "Appointment updated!";
	}
}
