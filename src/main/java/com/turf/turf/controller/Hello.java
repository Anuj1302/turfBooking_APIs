package com.turf.turf.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
   @GetMapping("/")
    public String HelloWorld(){
        System.out.println("Hello World");
        return "Welcome to create an API";
    }
}
