package com.example.hospitalsystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.hospitalsystem.Entity.Appointment;
import com.example.hospitalsystem.Entity.Doctor;
import com.example.hospitalsystem.Entity.Patient;

@Repository
public interface AppointmentRepository extends JpaRepository <Appointment, Long>{
	
	 List<Appointment> findByDoctor(Doctor doctor);

	 List<Appointment> findByPatient(Patient patient);
	 
}
