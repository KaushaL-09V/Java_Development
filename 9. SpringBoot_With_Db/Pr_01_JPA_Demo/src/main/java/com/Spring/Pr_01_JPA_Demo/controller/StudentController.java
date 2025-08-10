package com.Spring.Pr_01_JPA_Demo.controller;


import com.Spring.Pr_01_JPA_Demo.entity.Student;
import com.Spring.Pr_01_JPA_Demo.repo.StudentRepo;
import com.Spring.Pr_01_JPA_Demo.service.StudentService;
import jdk.dynalink.linker.LinkerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/std")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/save")
    public Student createStudent(@RequestBody Student student){
        return studentService.saveStudent(student);
    }

    @GetMapping("/all")
    public List<Student> getAllStudents(){
        List<Student> allStudentData = studentService.getAllStudentData();
        return allStudentData;
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id){
        return studentService.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Integer id,@RequestBody Student student){

    }

//    public Student getStudentById(@PathVariable("id") Integer ggg){
//        return studentService.getStudentById(ggg);
//    }

//    http://localhost:8080/api/std?id=2
//    @GetMapping
// public Student getStudentById(@RequestParam Integer ggg){
//        return studentService.getStudentById(ggg);
//    }

}
