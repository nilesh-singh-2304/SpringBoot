package com.javaProj.javaProj.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddStudentRequestDto {

    private String name;

    //this validation comes from jakarta
    @Email
    @NotBlank(message = "Email is required ")
    private String email;

    //neeche ka saara code replace ho jaata hh @data annotation se

    // public StudentDto(Long id , String name , String email) {
    //     this.id = id;
    //     this.name = name;
    //     this.email = email;
    // }

    // public StudentDto() {}

    // //gettersand setters for id , name and mail
    // public Long getId() {
    //     return id;
    // }

    // public void setId(Long id) {
    //     this.id = id;
    // }

    // public String getName() {
    //     return name;
    // }

    // public void setName(String name) {
    //     this.name = name;
    // }

    // public String getEmail() {
    //     return email;
    // }

    // public void setEmail(String email) {
    //     this.email = email;
    // }
}
