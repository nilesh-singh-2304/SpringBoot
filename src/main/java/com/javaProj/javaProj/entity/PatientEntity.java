package com.javaProj.javaProj.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.springframework.stereotype.Indexed;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(
    name = "patientsss",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "unique_email_constraint",
            columnNames = {"email"}
        ),
        @UniqueConstraint(
            name = "unique_name_dob_constraint",
            columnNames = {"name", "dob"}
        )
    },
    indexes = {
        @Index(name = "idx_email", columnList = "email"),
        @Index(name = "idx_name_dob", columnList = "name, dob") //indexed field k upr search fast ho jaata hh 
    }
)
public class PatientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false , length = 100)
    private String name;
    private LocalDate dob;

    @OneToOne
    @MapsId    //ab patient table m ID store nhi hogi , bs ek userID hogi , i.e. it will map userID with patientID
    //as logically bhi koi user he patient hoga , bina user k toh patent hoga nhi toh userID hmare paas hogi hee
    private UserEntity user;

    @Column(unique = true , nullable = false)
    private String email;
    private String gender;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    // @OneToOne(cascade = {CascadeType.MERGE , CascadeType.PERSIST}) //owning side of the relationship , parent k changes child m propogate ho jyenge through cascade
    @OneToOne(cascade = {CascadeType.ALL} , orphanRemoval = true)
    //persist first time save krn p , and merge update krn k time pr
    @JoinColumn(name = "Insurance_ID")  //this is the join column , by default it will be insurance_id
    private InsuranceEntity insurance;  //this is the join column , by default it will be insurance_id

    //yha t toh yeh ek unidirectional mapping hh , mtlb sirf patient entity se insurance entity ko access kr paenge , insurance entity se patient entity ko nhi
    //this is unidirectional mapping
    //to access patients from insurance entity , we have to make bidirectional mapping


    @OneToMany(mappedBy = "patient" , cascade = {CascadeType.REMOVE} , orphanRemoval = true , fetch = FetchType.EAGER) //mapped by patient field in appointment entity
    @ToString.Exclude  //ya toh yeh krlo ya fr fetchtype eager krlo vrna , lazy p kya ho rha hh ki usk table se appointment fetch krn se phle he session khtm ho jaa rha hh , isliye lazy loading m exception aa rha hh
    //pr eager m kya hota h ki patient aate he appointments aa jaate h => exta db calls hoti h toh hm mostly fetchtype lazy he rkhte h
     //orphan removal by default flase hota hh , iska mtlb hh ki agar appointment entity ko patient entity se hata diya jaaye , toh bhi appointment entity db m rahegi , true krne p appointment entity db se delete ho jaayegi
     //it saya bina parent k child ko hm delete kr denge
    private List<AppointmentEntity> appointments = new ArrayList<>(); // Initialize the list


}
