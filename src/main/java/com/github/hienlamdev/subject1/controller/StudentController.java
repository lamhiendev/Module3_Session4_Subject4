package com.github.hienlamdev.subject1.controller;

import com.github.hienlamdev.subject1.dto.response.ApiResponse;
import com.github.hienlamdev.subject1.dto.response.StudentCreateRequest;
import com.github.hienlamdev.subject1.model.Student;
import com.github.hienlamdev.subject1.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService studentService;
    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(@RequestBody StudentCreateRequest request) {
        try{
            return new ResponseEntity<>(new ApiResponse<>(true, "Create Student success", studentService.create(request)), HttpStatus.OK);
        }catch (RuntimeException e){
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.BAD_REQUEST);
        }
    }
}
