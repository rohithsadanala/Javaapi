package com.example.schoolmarks.Repositoty;

import com.example.schoolmarks.Entity.Marks;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarksRepo extends JpaRepository<Marks, Integer> {
}
