package com.example.schoolmarks.Controller;

import com.example.schoolmarks.Entity.Marks;
import com.example.schoolmarks.Service.MarksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MarksController {

    @Autowired
    MarksService marksService;

    @PostMapping("/marks")
    public Marks addmarks(@RequestBody Marks marks){
        return marksService.addmarks(marks);
    }
}
