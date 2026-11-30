package com.example.MyTester.core.fixture;

import com.example.MyTester.core.model.Client;
import com.example.MyTester.core.model.Person;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final FakePerson fakePerson;
    private final FakeClient fakeClient;
    private final FakeGoal fakeGoal;


    public DataSeeder(FakePerson fakePerson,
                      FakeClient fakeClient,
                      FakeGoal fakeGoal){
        this.fakePerson = fakePerson;
        this.fakeClient = fakeClient;
        this.fakeGoal = fakeGoal;
    }

    @Override
    @Transactional
    public void run(String... args) {
        List<Person> p = fakePerson.run();
        List<Client> c = fakeClient.created(p);
        fakeGoal.create(c);
    }
}
