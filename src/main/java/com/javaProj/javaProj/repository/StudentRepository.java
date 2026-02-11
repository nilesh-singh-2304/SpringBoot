package com.javaProj.javaProj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.javaProj.javaProj.dto.StudentDto;
import com.javaProj.javaProj.entity.StudentEntity;


//we connect the repository to the controller 
//repository is connected to the entity which is the one which we want to fetch from the database
//entity is basically the ORM using hibernate to connect to the Db
@Repository
public interface StudentRepository extends JpaRepository<StudentEntity , Long> {  //type of entity and the ID of the entity

}
