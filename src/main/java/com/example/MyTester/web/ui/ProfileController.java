package com.example.MyTester.web.ui;

import com.example.MyTester.core.model.Client;
import com.example.MyTester.core.model.Person;
import com.example.MyTester.core.services.impl.PersonDataServiceImpl;
import com.example.MyTester.core.services.model.PersonView;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ProfileController {

    private PersonDataServiceImpl personDataServiceImpl;

    public ProfileController(PersonDataServiceImpl personDataServiceImpl){
        this.personDataServiceImpl = personDataServiceImpl;
    }

    @GetMapping("/profile")
    public String showProfile(Model model){
        List<PersonView> personViewList = personDataServiceImpl.getAllPeople();
        PersonView personView = personDataServiceImpl.getPersonById(1L);
        model.addAttribute("people",personViewList);
        model.addAttribute("user",personView);
        return "profile";
    }
}
