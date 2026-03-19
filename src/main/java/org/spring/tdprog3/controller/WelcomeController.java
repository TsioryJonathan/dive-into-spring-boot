package org.spring.tdprog3.controller;

import org.spring.tdprog3.service.WelcomeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class WelcomeController {
    private final WelcomeService welcomeService;
    public WelcomeController(WelcomeService welcomeService) {
        this.welcomeService = welcomeService;
    }

    @GetMapping("/welcome")
    public  ResponseEntity<String> welcome(@RequestParam String name) {
        if(name == null || name.trim().isEmpty() ) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Name is required");
        }
        return ResponseEntity.status(HttpStatus.OK).body(welcomeService.getWelcomeMessage(name));
    }
}
