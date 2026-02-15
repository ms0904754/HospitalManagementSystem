package com.management.hospital;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import com.management.hospital.Entity.Patient;
import com.management.hospital.Enums.BloodGroupType;
import com.management.hospital.dto.BloodGroupByTypeRepoEntity;
import com.management.hospital.repository.PatientRepository;
import com.management.hospital.service.PatientService;

@SpringBootTest
public class PatientTests {
    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private PatientService patientservice;

    @Test
    public void TestPatient(){
        List<Patient> patientlist = patientRepo.findAll();
       for(Patient p: patientlist)
       {
          System.out.println(p);
       }
    }

    @Test
    public void checkPatient()
    {
      List<Patient> p = patientRepo.findByBloodGroup(BloodGroupType.A_POS);
      for(Patient a:p)
      {
        System.out.println(a);
      }
      
      List<BloodGroupByTypeRepoEntity> groupType = patientRepo.countBloodGroupByType();
      for(BloodGroupByTypeRepoEntity a:groupType)
      {
        System.out.println(a);
      }

      // int rowUpdated = patientRepo.updateNameWithId("Manav garg", 3L);
      // System.out.println(rowUpdated);

       Page<Patient> getpatients = patientRepo.getPatient(PageRequest.of(0, 2,Sort.by("name"))); //sort by is optional
      for(Patient a:getpatients)
      {
        System.out.println(a);
      }

    }
}
