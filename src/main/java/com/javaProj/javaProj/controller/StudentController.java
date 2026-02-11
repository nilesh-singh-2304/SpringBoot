package com.javaProj.javaProj.controller;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.javaProj.javaProj.dto.AddStudentRequestDto;
import com.javaProj.javaProj.dto.StudentDto;
import com.javaProj.javaProj.entity.StudentEntity;
import com.javaProj.javaProj.repository.StudentRepository;
import com.javaProj.javaProj.service.StudentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService; // ✅ Constructor injection (REQUIRED for final fields)
    private final ModelMapper modelMapper;

    // ✅ Constructor injection (REQUIRED for final fields)
    // public StudentController(StudentRepository studentRepository) {
    // this.studentRepository = studentRepository;
    // }

    @GetMapping("/students")
    public StudentDto getStudent() {
        return new StudentDto(4L, "Nilesh", "nilesh@nilesh.com");
    }

    @GetMapping("/getAllStudents")
    public ResponseEntity<List<StudentDto>> getAllStudents() {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getAllStudents());
    }

    // @GetMapping("/student/{id}")
    // public StudentDto getStudentById(@PathVariable Long id) {
    //     return new StudentDto(id, "Nilesh", "nilesh@nilesh.com");
    // }

    @GetMapping("/students/{id}")
    public ResponseEntity<StudentDto> getStudenstById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getStudentById(id));
        // return "path Variable id is : " + id;
    }

    @GetMapping("/users")
    public String getUser(
            @RequestParam int id,
            @RequestParam String name) {

                 //jb hm controller layer ya fr service layer m aa jaate hh tb hm security context ko kbhi bhi access kr skte hh 
                //and easily security context se data nikaal skte h ese :
                // SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        return "ID: " + id + ", Name: " + name;
    }

    //jb hm controller layer ya fr service layer m aa jaate hh tb hm security context ko kbhi bhi access kr skte hh 
    //and easily security context se data nikaal skte h
    // SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    

    @PostMapping("/addStudent")
    public ResponseEntity<StudentDto> addStudent(@RequestBody @Valid AddStudentRequestDto addStudentRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(addStudentRequestDto));
    }

    @DeleteMapping("/deleteStudent/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        // studentService.deleteStudent(id);
        System.out.println("Delete called for " + id);
        return ResponseEntity.status(HttpStatus.OK).body(studentService.deleteStudent(id));
    }

    //Db m object ko poora change krn k lie put mapping 
    //Db m object ko partial change krn k lie patch mapping

}
