package com.management.hospital.Entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Department {
 @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable=false, length=100,unique=true)
    private String name;
    
    @OneToOne
    private Doctor headDoctor;
    
    @ManyToMany
    @JoinTable(
        name="my_dept_doctors",
         joinColumns=@JoinColumn(name="dept_id"),
         inverseJoinColumns=@JoinColumn(name="doctor_id")
    )
    private Set<Doctor> doctors = new HashSet<>();
}
