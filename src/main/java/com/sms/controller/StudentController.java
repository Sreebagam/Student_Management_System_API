package com.sms.controller;

import com.sms.entity.Student;
import com.sms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService service;


    @PostMapping
    public Student addStudent(@RequestBody Student student) {

        return service.saveStudent(student);
    }


    @GetMapping
    public List<Student> getStudents(){

        return service.getStudents();

    }


    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id){

        return service.getStudentById(id);

    }


    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id){

        service.deleteStudent(id);

        return "Deleted";

    }


    @PutMapping
    public Student updateStudent(@RequestBody Student student){

        return service.updateStudent(student);

    }

}