package com.example.MyTester.core.services;

import com.example.MyTester.core.model.Person;
import com.example.MyTester.core.services.model.PersonView;

import java.util.List;

public interface PersonDataService {

    List<PersonView> getAllPeople();

    PersonView getPersonById(Long id);
}
