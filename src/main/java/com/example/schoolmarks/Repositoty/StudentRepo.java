package com.example.schoolmarks.Repositoty;

import com.example.schoolmarks.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Long> {
}
