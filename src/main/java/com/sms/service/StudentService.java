package com.sms.service;

import com.sms.entity.Student;
import com.sms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository repository;


    public Student saveStudent(Student student){

        return repository.save(student);

    }


    public List<Student> getStudents(){

        return repository.findAll();

    }


    public Student getStudentById(int id){

        return repository.findById(id).orElse(null);

    }


    public void deleteStudent(int id){

        repository.deleteById(id);

    }


    public Student updateStudent(Student student){

        return repository.save(student);

    }

}