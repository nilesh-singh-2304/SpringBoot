package com.javaProj.javaProj.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class AppointmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmetTime;

    @Column(length = 600)
    private String reason;

    @ManyToOne
    @JoinColumn(nullable = false)
    private PatientEntity patient;

    @ManyToOne
    @JoinColumn(nullable = false)
    private DoctorEntity doctor;

    //yha hmne cascade define nhi kie hh as we dont want ki agr hm appointment m kuch change kre toh voh chiz patient ya doctor ko affect kre
    //but we've defined cascade in patient and doctor as agr unm kuch change hua toh hm ism usk changes propogate krenge 
    
}
