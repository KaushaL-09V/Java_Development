package com.Kaushal.Pr_02_RestApp.service;

import com.Kaushal.Pr_02_RestApp.dto.Person;

import java.util.List;

public interface PersonService {

    List<Person> getAllPersonData();

    List<Person> filterDataBasedOnGender(List<Person> personList);
}
