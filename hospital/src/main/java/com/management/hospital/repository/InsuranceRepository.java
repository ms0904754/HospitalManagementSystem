package com.management.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.management.hospital.Entity.Insurance;

public interface InsuranceRepository extends JpaRepository<Insurance, Long>{

}
