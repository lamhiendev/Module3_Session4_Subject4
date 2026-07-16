package com.github.hienlamdev.subject1.controller;

import com.github.hienlamdev.subject1.dto.response.ApiResponse;
import com.github.hienlamdev.subject1.dto.response.EnrollmentRequest;
import com.github.hienlamdev.subject1.dto.response.StudentCreateRequest;
import com.github.hienlamdev.subject1.model.StudentEnrollment;
import com.github.hienlamdev.subject1.service.StudentEnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students/enrollments")
public class EnrollmentController {
    private final StudentEnrollmentService studentEnrollmentService;
    @Autowired
    public EnrollmentController(StudentEnrollmentService studentEnrollmentService) {
        this.studentEnrollmentService = studentEnrollmentService;
    }
    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentEnrollment>>> getAllEnrollments() {
        List<StudentEnrollment> studentEnrollments = studentEnrollmentService.getAllEnrollments();
        ApiResponse<List<StudentEnrollment>> response = new ApiResponse<>(true, "Enrollments retrieved successfully", studentEnrollments);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<StudentEnrollment>> getEnrollmentById(@PathVariable Long id) {
        StudentEnrollment studentEnrollment = studentEnrollmentService.getEnrollmentById(id);
        ApiResponse<StudentEnrollment> response = new ApiResponse<>(true, "Enrollment retrieved successfully", studentEnrollment);
        return ResponseEntity.ok(response);
    }
    @PostMapping
    public ResponseEntity<ApiResponse<StudentEnrollment>> createEnrollment(@RequestBody EnrollmentRequest request) {
        try{
            return new ResponseEntity<>(new ApiResponse<>(
                    true,
                    "Enrollment success",
                    studentEnrollmentService.enrollStudent(request.getStudId(), request.getCourseId())
            ), HttpStatus.CREATED);
        }catch (RuntimeException e){
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }
//    @PutMapping("/{id}")
//    public ResponseEntity<ApiResponse<StudentEnrollment>> updateEnrollment(@PathVariable Long id, @RequestBody StudentEnrollment studentEnrollment) {
//        StudentEnrollment studentEnrollment_updated = studentEnrollmentService.updateEnrollment(id, studentEnrollment);
//        if(studentEnrollment_updated == null){
//            return ResponseEntity.notFound().build();
//        }
//        ApiResponse<StudentEnrollment> response = new ApiResponse<>(true, "Enrollment updated successfully", studentEnrollment_updated);
//        return ResponseEntity.ok(response);
//    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEnrollment(@PathVariable Long id) {
        StudentEnrollment deleted = studentEnrollmentService.deleteEnrollmentById(id);
        if (deleted == null) {
            return ResponseEntity.notFound().build();
        }
        ApiResponse<Void> response = new ApiResponse<>(true, "Enrollment deleted successfully", null);
        return ResponseEntity.ok(response);
    }
}
