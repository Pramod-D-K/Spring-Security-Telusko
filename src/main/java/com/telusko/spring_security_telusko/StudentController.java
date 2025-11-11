package com.telusko.spring_security_telusko;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<Student> students= new ArrayList<>(List.of(
            new Student(1,"pramod",60),
            new Student(2,"AAAA",80)
    ));
    @GetMapping("/students")
    public List<Student> getStudents(){
        return students;
    }

    @GetMapping("/getToken")
    public CsrfToken getToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping ("/students")
    public Student addStudent(@RequestBody Student student){
        students.add(student);
        return student;
    }
}
