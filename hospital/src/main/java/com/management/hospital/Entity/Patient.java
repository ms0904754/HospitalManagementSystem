package com.management.hospital.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.management.hospital.Enums.BloodGroupType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(
    uniqueConstraints = {   // generally used when need composite key not only single attribute unique
        @UniqueConstraint(name = "unique_patient_name_birthdate", columnNames = {"name","birthDate"}), 
    },
    indexes={
        @Index(name = "idx_patient_birthdate", columnList = "birthDate")
    }
)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;
    private LocalDate birthDate;
    
    @Column(unique = true)
    private String email;
    private String gender;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;

    @OneToOne(cascade={CascadeType.PERSIST,CascadeType.MERGE},orphanRemoval=true)               // cascade usme use hoga jo parent hoga mtlb jo child pe dependent nhi hoga here patient can exist without insurance but reverse is not true
    @JoinColumn(name="patient_insurance_id")    // it is present in the owning side
    private Insurance insurance;

    @OneToMany(mappedBy="patient",cascade=CascadeType.REMOVE, orphanRemoval=true)   
    List<Appointment> appointments;
}
