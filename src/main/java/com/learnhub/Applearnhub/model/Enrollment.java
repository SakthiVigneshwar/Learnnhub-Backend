package com.learnhub.Applearnhub.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "enrollments")
public class Enrollment {
    private String course;
    @Id
    private String name;

    private String email;
    private String phone;

    private LocalDate date;



}
