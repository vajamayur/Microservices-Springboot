package com.example.Student;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.Student.Stud_Con.Stud;

@RestController
public class Helllo {
    
    @GetMapping("/hello")
    public String hello(){
        return "Hello, World!";
    }
    
    @GetMapping("/student")
    public Stud geStud(){
        return new Stud(1, "Mayur Vaja", "Computer Science");
    }

    
}
