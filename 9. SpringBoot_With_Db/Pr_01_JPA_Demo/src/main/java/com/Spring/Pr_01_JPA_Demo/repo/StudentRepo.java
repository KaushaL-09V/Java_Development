package com.Spring.Pr_01_JPA_Demo.repo;

import com.Spring.Pr_01_JPA_Demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;


//CrudRepository have no repository bean so we use the JpaRepository
//public interface StudentRepo extends CrudRepository<Student,Integer> {
//
//}

@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {

}


