package com.spring.restapi;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @Autowired
    StudentRepo repo;

    @PostMapping("addStudent")
    public String addStudent(@RequestBody Student student){
        repo.save(student);
        return "Data added";
    }

    @GetMapping("allStudent")
    public List< Student >getdata(){
        return repo.findAll();
    }

    @PutMapping("updateStudent/{id}")
    public String changeData(@RequestBody Student student,@PathVariable Integer id){
        student.setId(id);
        repo.save(student);
        return "Student Updated";
    }

    @DeleteMapping("removeStudent/{id}")
    public String removeStd(@PathVariable Integer id){
        repo.deleteById(id);
        return "Student Deleted";
    }

}
