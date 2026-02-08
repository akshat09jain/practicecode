package com.example.practiceCode.apr.StudentApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

public interface StudentService {

    Student getStudentById(int id);
    void addStudent(Student s);
    List<Student> getStudentByNameStartingWithSomeChars(Character c);
}
