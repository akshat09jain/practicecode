package com.example.practiceCode.apr.StudentApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{

    @Autowired
    StudentRepository repo;

    @Override
    public Student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void addStudent(Student s) {
            repo.save(s);
    }

    @Override
    public List<Student> getStudentByNameStartingWithSomeChars(Character c) {
        return repo.getStudentByNameStartingWithSomeChars(c);
    }
}
