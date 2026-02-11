package com.example.schoolmarks.Controller;

import com.example.schoolmarks.Entity.Student;
import com.example.schoolmarks.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/student")
    public Student CreateNewStudentDetails(@RequestBody Student student){
        return studentService.CreateNewStudentDetails(student);
    }

}
