package com.example.hospitalsystem.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hospitalsystem.Entity.Appointment;
import com.example.hospitalsystem.Entity.Doctor;
import com.example.hospitalsystem.Entity.Patient;
import com.example.hospitalsystem.Repository.AppointmentRepository;
import com.example.hospitalsystem.Repository.DoctorRepository;
import com.example.hospitalsystem.Repository.PatientRepository;

@Service
public class AppointmentService {

	@Autowired
	AppointmentRepository appRep;
	
	@Autowired
	DoctorRepository docRep;
	
	@Autowired
	PatientRepository patRep;

	public List<Appointment> getAppointments(){
		return appRep.findAll();
	}

	public Optional<Appointment> getAppointmentById (Long id){
		return appRep.findById(id);
	}
	
	public List<Appointment> findAppointmentByDoctorId (Long docId){
		Doctor doctor = docRep.findById(docId).get();
		return appRep.findByDoctor(doctor);
	}
	
	public List<Appointment> findAppointmentByPatientId (Long patId){
		Patient patient = patRep.findById(patId).get();
		return appRep.findByPatient(patient);
	}
	
	public String createAppointment(Long doctorId, Long patientId, LocalDateTime appointmentDate) {
		Doctor doctor = docRep.findById(doctorId).get();       
		Patient patient = patRep.findById(patientId).get();
		
		Appointment appointment = new Appointment();
		appointment.setDoctor(doctor);
		appointment.setPatient(patient);
		appointment.setAppointmentDate(appointmentDate);

		appRep.save(appointment);
		   
	    return "Appointment saved!";    
	}
	
	 public String deleteAppointment(Long id) {
		 appRep.deleteById(id);
		 return "Appointment deleted!";
	 }
	 
	 public void updateAppointment(Long id, LocalDateTime appointmentDate) {
		Appointment appointment = appRep.findById(id).get();
		appointment.setAppointmentDate(appointmentDate);
		appRep.save(appointment);
	}
}
