package com.example.hospitalsystem.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.hospitalsystem.Entity.Doctor;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long>  {

	Optional<Doctor> findByNameAndSurname(String name, String surname);
	
	List<Doctor> findByClinicId(Long clinicId);
}

