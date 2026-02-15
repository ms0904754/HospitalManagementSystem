package com.management.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.management.hospital.Entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor,Long>{

}
