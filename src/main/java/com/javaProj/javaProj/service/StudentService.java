package com.javaProj.javaProj.service;

import java.util.List;


import com.javaProj.javaProj.dto.AddStudentRequestDto;
import com.javaProj.javaProj.dto.StudentDto;

public interface StudentService {

    List<StudentDto> getAllStudents();
    StudentDto getStudentById(Long id);
    StudentDto createStudent(AddStudentRequestDto addStudentRequestDto);
    String deleteStudent(Long id);

}
