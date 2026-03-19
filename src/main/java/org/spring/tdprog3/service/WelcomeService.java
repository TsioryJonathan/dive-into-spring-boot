package org.spring.tdprog3.service;

import org.springframework.stereotype.Service;

@Service
public class WelcomeService {
    public String getWelcomeMessage(String name) {
        return "Welcome, " + name;
    }
}
