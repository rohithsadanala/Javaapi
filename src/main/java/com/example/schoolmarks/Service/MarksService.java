package com.example.schoolmarks.Service;

import com.example.schoolmarks.Entity.Marks;
import com.example.schoolmarks.Repositoty.MarksRepo;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MarksService {

    @Autowired
    MarksRepo marksRepo;

    public Marks addmarks(Marks marks) {
        return marksRepo.save(marks);
    }

}
