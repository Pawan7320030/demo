package com.demo_test.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/view/v1/api")
public class WelcomeController {
    @GetMapping("/welcome")
    public String welcome(){
        return "welcome to imaginary World access by the server";
    }
}
