package com.Fita.demosec12pm.Controller;


import com.Fita.demosec12pm.Entity.StudentModel;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    private List<StudentModel> students = new
            ArrayList<>(List.of(
                    new StudentModel(1,"Shanthi", 60 ),
                    new StudentModel(2, "karthi", 70)
    ));

    @GetMapping("/students")
    public List<StudentModel> getStudents(){

        return students;
    }
    @GetMapping("/csrf-token")
    public CsrfToken getCsrf(HttpServletRequest req){

        return (CsrfToken) req.getAttribute("_csrf");
    }


    @PostMapping("/students")
    public StudentModel addstudent(@RequestBody StudentModel student){
        students.add(student);
        return student;
    }

}
