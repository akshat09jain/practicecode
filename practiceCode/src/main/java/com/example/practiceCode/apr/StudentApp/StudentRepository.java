package com.example.practiceCode.apr.StudentApp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {

    @Query(value = "select * from Student where name LIKE :inputc%",nativeQuery = true)
    List<Student> getStudentByNameStartingWithSomeChars(@Param("inputc") Character c);
}
