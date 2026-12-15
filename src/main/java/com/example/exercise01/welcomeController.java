package com.example.exercise01;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class welcomeController {

    @GetMapping("/name")
    public String name(){
        return "My name is: Jumana Atallah.";
    }

    @GetMapping("/age")
    public String age(){
        return "My age is: 24 years old.";
    }

    @GetMapping("/check")
    public String check(){
        return "Everything OK.";
    }

    @GetMapping("/health")
    public String health(){
        return "Server health is up and running";
    }

    @GetMapping("/names")
    public List<String> names(){
        List<String> list = new ArrayList<>();
        list.add("Jumana");
        list.add("yara");
        list.add("lana");
        return list;
    }
}
