package com.example.schoolmarks.Service;

import com.example.schoolmarks.Entity.Student;
import com.example.schoolmarks.Repositoty.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public Student CreateNewStudentDetails(Student student) {
        return studentRepo.save(student);
    }
}
