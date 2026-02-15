package com.management.hospital.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.management.hospital.Entity.Patient;
import com.management.hospital.Enums.BloodGroupType;
import com.management.hospital.dto.BloodGroupByTypeRepoEntity;

import jakarta.transaction.Transactional;

public interface PatientRepository extends JpaRepository<Patient,Long>{
    Patient findByName(String name);

    @Query("Select p from Patient p")
    Page<Patient> findAllPatients(Pageable pageable);

    List<Patient> findByNameEndingWith(String suffix);
    // List<Patient> findByBloodGroup(BloodGroupType bloodgroup);
    //or
    @Query("select p from Patient p where p.bloodGroup = :bg")
    List<Patient> findByBloodGroup(@Param("bg") BloodGroupType bg);

    // @Query("select p.bloodGroup,count(p) from Patient p group by p.bloodGroup")
    // List<Object[]> countBloodGroupByType();

    @Query("select new com.management.hospital.dto.BloodGroupByTypeRepoEntity(p.bloodGroup, count(p)) from Patient p group by p.bloodGroup")  // this is called projection
    List<BloodGroupByTypeRepoEntity> countBloodGroupByType();

    @Query("select p from Patient p")
    Page<Patient> getPatient(Pageable pageable);


    @Transactional
    @Modifying
    @Query("update Patient p set p.name = :name where p.id=:id")
    int updateNameWithId(@Param("name") String name, @Param("id") long id);
}
