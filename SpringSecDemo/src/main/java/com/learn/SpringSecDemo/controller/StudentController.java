package com.learn.SpringSecDemo.controller;

import com.learn.SpringSecDemo.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    //We crearted a list of students.
    private List<Student> students= new ArrayList<>(List.of(
            new Student(1, "Vinay", 92),
            new Student(2, "Kumar", 95)
    ));

    @GetMapping("/students")
    public List<Student> getStudents(){
        return students;
    }

    @GetMapping("/csrf-token") //we need Csrf Token, it will also same like as  SessionID. To get Csrf Token we have to  .getAttribute(_csrf)
    public CsrfToken getCsrfToken(HttpServletRequest request){ //CSRF( Cross Site Request Forgery)
     return (CsrfToken) request.getAttribute("_csrf"); //Here Attribute means that is the name of token which is _csrf, we can find the name in browser by logging out from the spring security in web page. Click on the logout page and go to view page source at there you will find the attribute name. And the type is hidden for that name.

    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student){ //@RequestBody annotation is used for to parse the incoming request, and
                                                             // @ResponseBody is used to convert your object into HTTP response in the form of Client is expecting like JSOn,xml.
        students.add(student);
        return student;
    }
}
