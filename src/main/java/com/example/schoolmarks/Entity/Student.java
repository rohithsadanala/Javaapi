package com.example.schoolmarks.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue

    @Column(name = "/STUDENT_ID")
    private Long id;

    @Column(name="/STUDENT_NAME")
    private String name;

    @Column(name="/STUDENT_AGE")
    private int age;

}
