package com.ritesh.controller;

import com.ritesh.dto.StudentDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
    @GetMapping("/student")
    public StudentDto getStudent(){
        return new StudentDto(1, "ritesh");
    }

    @GetMapping("/student/id")
    public StudentDto getStudentWithId(){
        return new StudentDto(1, "ritesh");
    }
}
