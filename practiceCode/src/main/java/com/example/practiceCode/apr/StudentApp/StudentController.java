package com.example.practiceCode.apr.StudentApp;

import com.google.cloud.spring.pubsub.core.PubSubTemplate;
import com.google.gson.Gson;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private static final Logger log = LoggerFactory.getLogger(StudentController.class);
    private final Gson gson = new Gson(); // For JSON serialization

    @Autowired
    StudentService service;

    @Autowired
    private PubSubTemplate pubSubTemplate;

    @Value("${student.db.password}")
    private String pswd;
    @PostConstruct
    public void init() {
        System.out.println("Secret password is: " + pswd);
    }
    @GetMapping("/getStudentById")
    public Student getStudent(@RequestParam int id){
       return service.getStudentById(id);
    }

    @PostMapping("/addStudent")
    public void addStudent(@RequestBody Student student){
        service.addStudent(student);
    }
    @GetMapping("/getStudentByNameStartingWithSomeChars/{c}")
    public List<Student> getStudentByNameStartingWithSomeChars(@PathVariable Character c){
      return   service.getStudentByNameStartingWithSomeChars(c);
    }

    @PostMapping("/addStudentToPubSub")
    public String publishStudent(@RequestBody Student student) {
        System.out.println("Secret password is "+pswd);
        log.info("Secret password is "+pswd);
        String json = gson.toJson(student);
        pubSubTemplate.publish("student-topic", json);
        return "Published to Pub/Sub!";
    }

}
