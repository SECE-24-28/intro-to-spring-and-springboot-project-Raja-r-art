package com.raja.assignment1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IntroController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Spring Boot";
    }

    @GetMapping("/about")
    public String about() {
        return "This is Assignment 1 - Introduction to Spring Boot";
    }

    @GetMapping("/student")
    public String student() {
        return "Name: Raja R, Department: CSE(AIML)";
    }
}