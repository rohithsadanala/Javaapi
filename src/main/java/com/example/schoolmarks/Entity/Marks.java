package com.example.schoolmarks.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Marks {

    @Id
    @GeneratedValue

    @Column(name="Maths_Marks")
    private int maths;

    @Column(name="Physics_Marks")
    private int physics;

    @Column(name="Java_marks")
    private int java;
}
