package com.example.hospitalsystem.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.hospitalsystem.Entity.Clinic;

@Repository
public interface ClinicRepository extends JpaRepository<Clinic, Long>{
	
	 Optional<Clinic> findByName(String name);
	
}
