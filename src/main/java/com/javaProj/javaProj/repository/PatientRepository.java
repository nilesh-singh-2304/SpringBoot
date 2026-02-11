package com.javaProj.javaProj.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.javaProj.javaProj.entity.AppointmentEntity;
import com.javaProj.javaProj.entity.PatientEntity;

import jakarta.transaction.Transactional;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity, Long> {

    PatientEntity findByName(String name); //yeh method bna jo ki patient return krta h 
    //yeh hh jpa query methods : findBy + field name (name)

    PatientEntity findByEmail(String email); //yeh method bna jo ki patient return krta h
    //yeh hh jpa query methods : findBy + field name (email)

    PatientEntity findByDobOrEmail(LocalDate dob, String email); //yeh method bna jo ki patient return krta h
    //yeh hh jpa query methods : findBy + field name (dob , email)

    @Query("SELECT p from PatientEntity p WHERE p.gender = ?1") //custom query using jpql , ?1 can be replace by "":gender"
    List<PatientEntity> findByGender(String gender);

    //group by gender query
    @Query("select p.gender , count(p) from PatientEntity p group by p.gender") 
    List<Object[]> countPatientsByGender(@Param("gender") String gender);
    //isse jo response aa rha hh voh ek object hh , but its not ood way , we want ki jo response aaye uski ek class ho , usk lie well use projection 

    @Transactional //yha transactional krn se db m bhi changes honeg and agr yha nhi and bs test m transactional hoga to changes rollback ho jyenge
    @Modifying
    @Query("UPDATE PatientEntity p SET p.email = ?2 WHERE p.id = ?1")
    int updatePatientEmailById(@Param("id")Long id, @Param("email") String email);

    //we have support of pagination here too
    @Query(value = "SELECT * from patientsss" , nativeQuery = true)
    Page<PatientEntity> findAllPatientsNativeQuery(Pageable pageable); //page contains meta data also like total pages , current page , total elements etc

    @Query("SELECT p FROM PatientEntity p LEFT JOIN FETCH p.appointments") //fetching patients along with their appointments using join fetch
    List<PatientEntity> findAllPatientsWithApps();
}
