package com.management.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.management.hospital.Entity.Department;

public interface DepartmentRepository extends JpaRepository<Department,Long>{

}
