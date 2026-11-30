package com.example.MyTester.core.services.mapper;

import com.example.MyTester.core.model.Person;
import com.example.MyTester.core.services.model.PersonView;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper {

    public PersonView convertPersonToPersonView(Person person){
        if (person==null){
            return null;
        }
        final PersonView personView = new PersonView(
                person.getPersonId(),
                person.getFirstName(),
                person.getLastName(),
                person.getEmailAddress(),
                person.getMobilePhoneNumber(),
                person.getDateOfBirth(),
                person.getType(),
                person.getPasswordHash(),
                person.getCreatedAt()
        );

        return personView;
    }
}
