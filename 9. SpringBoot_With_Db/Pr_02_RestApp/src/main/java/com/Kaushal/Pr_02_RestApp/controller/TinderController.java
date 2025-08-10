package com.Kaushal.Pr_02_RestApp.controller;


import com.Kaushal.Pr_02_RestApp.dto.Person;
import com.Kaushal.Pr_02_RestApp.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
public class TinderController {

    @Autowired
    PersonService personService;


    @GetMapping("/getPersons")
    public List<Person> getAllPerson(){
        List<Person> allPersonData = personService.getAllPersonData();
        List<Person> filterData = personService.filterDataBasedOnGender(allPersonData);
        return filterData;
    }

    @PostMapping("/createPerson")
    public Person createUser(@RequestBody Person person){

        return person;
    }
}
