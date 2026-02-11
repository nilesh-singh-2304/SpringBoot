package com.javaProj.javaProj.entity;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor  
@AllArgsConstructor
public class DepartmentEntity {

    @Id
    @GeneratedValue(strategy =  jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false , unique = true , length = 100)
    private String name;

    @OneToOne
    @JoinColumn(nullable = false) 
    private DoctorEntity headDoctor; //head of department

    @ManyToMany //many-to-many m join tbale bnti hh , not join column
    //jha many-to-many defined hh vhi owning sode hoti hh
    @JoinTable(
        name = "dept_doct",
        joinColumns = @JoinColumn(name = "dept_id"),
        inverseJoinColumns = @JoinColumn(name = "doct_id")
    )
    private Set<DoctorEntity> doctors = new HashSet<>(); // initialize to avoid null pointer exception
}
