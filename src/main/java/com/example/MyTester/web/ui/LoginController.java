package com.example.MyTester.web.ui;

import org.hibernate.annotations.ConcreteProxy;
import org.springframework.web.bind.annotation.GetMapping;

@ConcreteProxy
public class LoginController {
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
