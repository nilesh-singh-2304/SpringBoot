package com.javaProj.javaProj.service.implementation;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.javaProj.javaProj.dto.AddStudentRequestDto;
import com.javaProj.javaProj.dto.StudentDto;
import com.javaProj.javaProj.entity.StudentEntity;
import com.javaProj.javaProj.repository.StudentRepository;
import com.javaProj.javaProj.service.StudentService;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class StudentServiceImplementation implements StudentService {

    private final StudentRepository studentRepository;
    public final ModelMapper modelMapper;
    @Override
    public List<StudentDto> getAllStudents(){
        List<StudentEntity> students = studentRepository.findAll();
        List<StudentDto> stm = students.stream().map(student -> new StudentDto(student.getId(), student.getName(), student.getEmail())).toList();
        return stm;
    }

    @Override
    public StudentDto getStudentById(Long id){
        StudentEntity student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student with id not found"));
        // return new StudentDto(student.getId(), student.getName(), student.getEmail());

        StudentDto studentData = modelMapper.map(student, StudentDto.class); 
        return studentData;
        //baar baar new and map nn krna pde isk lie we can use modelmapper which converts one model to the other
    }

    @Override
    public StudentDto createStudent(AddStudentRequestDto addStudentRequestDto){
        StudentEntity newStudent = modelMapper.map(addStudentRequestDto, StudentEntity.class);
        System.out.println(newStudent.getEmail() + " " + newStudent.getName());
        StudentEntity student = studentRepository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public String deleteStudent(Long id){
        StudentEntity delStudent = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Student with id not found"));
        studentRepository.delete(delStudent);
        return "Student with id " + id + " deleted successfully";
    }
}
