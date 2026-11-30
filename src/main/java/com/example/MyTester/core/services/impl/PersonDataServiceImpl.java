package com.example.MyTester.core.services.impl;

import com.example.MyTester.core.model.Person;
import com.example.MyTester.core.repository.PersonRepository;
import com.example.MyTester.core.services.PersonDataService;
import com.example.MyTester.core.services.mapper.PersonMapper;
import com.example.MyTester.core.services.model.PersonView;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PersonDataServiceImpl implements PersonDataService {

    private final static Logger LOGGER = LoggerFactory.getLogger(PersonDataServiceImpl.class);

    private final PersonRepository personRepository;
    private final PersonMapper personMapper;

    public PersonDataServiceImpl(PersonRepository personRepository,
                                 PersonMapper personMapper){
        if (personRepository == null) throw new NullPointerException();
        if (personMapper == null) throw new NullPointerException();
        this.personRepository = personRepository;
        this.personMapper = personMapper;
    }

    @Override
    public PersonView getPersonById(Long id){
        return personMapper.convertPersonToPersonView(personRepository.findById(id).orElseThrow());
    }

    @Override
    public List<PersonView> getAllPeople(){
        final List<Person> personList = personRepository.findAll();
        final List<PersonView> personViewList = personList.stream().map(this.personMapper::convertPersonToPersonView).toList();
        LOGGER.info("{} sent", personViewList.size());
        return personViewList;
    }
}
