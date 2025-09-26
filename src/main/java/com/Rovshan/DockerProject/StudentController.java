package com.Rovshan.DockerProject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController
{
    @Autowired
    StudentRepo repo;


    @GetMapping ("/students")
    public List<Student> getStudent(){
        return List.of(new Student(1,"Rovshan",20,89.5),
                new Student(2,"Aysel",19,95.5),
                new Student(3,"Kamran",21,78.5));
    }
}
