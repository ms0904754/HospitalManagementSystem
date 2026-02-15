package com.management.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.management.hospital.Entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long>{

}
