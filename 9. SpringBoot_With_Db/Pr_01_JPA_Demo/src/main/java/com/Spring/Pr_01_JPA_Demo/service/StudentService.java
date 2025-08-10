package com.Spring.Pr_01_JPA_Demo.service;

import com.Spring.Pr_01_JPA_Demo.entity.Student;
import com.Spring.Pr_01_JPA_Demo.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepo studentRepo;

    public Student saveStudent(Student student){
        return studentRepo.save(student);
    }

    public List<Student> getAllStudentData(){
        List<Student> list = studentRepo.findAll();
        return list;
    }

    public Student getStudentById(Integer id){

        Optional<Student> byId = studentRepo.findById(id);
        Student student = byId.get();
        return student;
    }

    public Student updateStudent(Integer id,Student student){


        Student std =null;
        Optional<Student> StudentById = studentRepo.findById(id);
        if (StudentById.isPresent()){
            Student dbStudentObject = StudentById.get();
            dbStudentObject.setAge(student.getAge());
            dbStudentObject.setEmail(student.getEmail());
            dbStudentObject.setName(student.getName());



        }

    }
}
