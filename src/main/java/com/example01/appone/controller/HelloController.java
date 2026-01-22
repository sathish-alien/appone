package com.example01.appone.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World from Spring Boot Application!";
    }

    @GetMapping("/helloNew")
    public Map<String, String> helloNew() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Hello from Spring Boot API");
        return response;
    }

    @GetMapping("/Variables")
    public Map<String, String> Variables() {
        Map<String, String> response = new HashMap<>();
        int age = 25;
        String name = "Sathish";
        response.put("message", "Hello from Spring Boot API");
        response.put("age", String.valueOf(age));
        response.put("name", name);
        return response;
    }

}
