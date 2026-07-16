package com.github.hienlamdev.subject1.service;

import com.github.hienlamdev.subject1.model.Course;
import com.github.hienlamdev.subject1.model.Student;
import com.github.hienlamdev.subject1.model.StudentEnrollment;
import com.github.hienlamdev.subject1.repository.CourseRepository;
import com.github.hienlamdev.subject1.repository.StudentEnrollmentRepository;

import com.github.hienlamdev.subject1.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentEnrollmentService {
    private final StudentEnrollmentRepository studentEnrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    @Autowired
    public StudentEnrollmentService(StudentEnrollmentRepository studentEnrollmentRepository, StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentEnrollmentRepository = studentEnrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<StudentEnrollment> getAllEnrollments() {
        return studentEnrollmentRepository.findAll();
    }

    public StudentEnrollment getEnrollmentById(Long id) {
        return studentEnrollmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Enrollment not found"));
    }

    public StudentEnrollment enrollStudent(Long studentId, Long enrollmentId) {
        Student newStudent = studentRepository.findById(studentId).orElseThrow(() -> new RuntimeException("Student not found"));
        Course newCourse =  courseRepository.findById(enrollmentId).orElseThrow(() -> new RuntimeException("Course not found"));
        StudentEnrollment newEnrollment = new StudentEnrollment();
        newEnrollment.setStudent(newStudent);
        newEnrollment.setCourse(newCourse);
        return studentEnrollmentRepository.save(newEnrollment);
    }

//    public StudentEnrollment updateEnrollment(Long id, StudentEnrollment studentEnrollment) {
//
//    }

    public StudentEnrollment deleteEnrollmentById(Long id) {
        StudentEnrollment deleted = studentEnrollmentRepository.findById(id).orElseThrow(() -> new RuntimeException("Enrollment not found"));
        studentEnrollmentRepository.deleteById(id);
        return deleted;
    }
}
