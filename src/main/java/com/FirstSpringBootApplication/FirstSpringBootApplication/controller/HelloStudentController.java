package com.FirstSpringBootApplication.FirstSpringBootApplication.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class HelloStudentController {

    @GetMapping("/getMessage")
    public String helloStudents(){
        return "Hello Students";
    }
}
// http://localhost:8080/students
// http://localhost:8080/ end_point
// http://localhost:8080/students/getBook
// http://localhost:8080/students/getMessage