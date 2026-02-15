package com.management.hospital.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder   // this is other way to create object of insurance instead of new Insurance() like that
public class Insurance {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;

    @Column(nullable=false,unique=true,length=50)
    private String policyNumber;

    @Column(nullable=false,length=100)
    private String provider;

    @Column(nullable=false)
    private LocalDate validUntil;

    @CreationTimestamp
    @Column(nullable=false,updatable=false)
    private LocalDateTime createdAt;

    @OneToOne(mappedBy="insurance")
    private Patient patient;

}
