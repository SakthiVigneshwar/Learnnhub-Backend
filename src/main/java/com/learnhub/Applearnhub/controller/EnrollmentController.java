package com.learnhub.Applearnhub.controller;

import com.learnhub.Applearnhub.model.Enrollment;
import com.learnhub.Applearnhub.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3001")
@RequestMapping("/enrollment")
// Adjust this for your frontend
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping("/register")
    public String enrollStudent(@RequestBody Enrollment enrollment) {
        enrollmentService.enrollStudent(enrollment);
        return "Enrollment successful!";
    }

    @GetMapping("/all")
    public List<Enrollment> getAllEnrollments() {
        return enrollmentService.getAllEnrollments();
    }
}
