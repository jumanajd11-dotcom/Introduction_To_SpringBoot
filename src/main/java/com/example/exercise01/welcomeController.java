package com.example.exercise01;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

//Basic Idea with different data Type.
@RestController
public class welcomeController {

    //1-return name
    @GetMapping("/name")
    public String name() {
        return "My name is: Jumana Atallah.";
    }

    //2-return age(As String)
    @GetMapping("/age")
    public String age() {
        return "My age is: 24 years old.";
    }

    //3-return String Message if age>18 or not.
    @GetMapping("/checkage")
    public String checkage() {
        int age = 24;
        if (age > 18) {
            return "You can register now.";
        } else {
            return "You can't register, you are young";
        }
    }

    //4-return password.
    @GetMapping("/password")
    public String password() {
        return "Jumana009@At11"; //Example
    }

    //5-return Phone number
    @GetMapping("/phoneNumber")
    public int phoneNumber() {
        return 590494481;
    }

    //6-return (true/ false)
    @GetMapping("/isEmployee")
    public boolean isEmployee() {
        return true;
    }

    //7-return salary (double)
    @GetMapping("/salary")
    public double salary() {
        return 100000.0;
    }

    //8-check if salary greater than 20.000 or not.
    @GetMapping("/checkSalary")
    public String checkSalary() {
        double salary = 100000.0;
        if (salary > 20.000) {
            return "Salary greater than 20.000";
        } else {
            return "Salary less than 20.000";
        }
    }

    //9-Calculate total Salary.
    @GetMapping("/totalSalary")
    public double totalSalary() {
        double salary = 100000.0;
        double totalSalary = salary * 12.0;
        return totalSalary;
    }

    //10-return String for check
    @GetMapping("/check")
    public String check() {
        return "Everything OK.";
    }

    //11-return String id running
    @GetMapping("/health")
    public String health() {
        return "Server health is up and running";
    }

    //12-return list of Student id

    @GetMapping("/id")
    public List<Integer> id() {
        List<Integer> idList = new ArrayList<>();
        idList.add(1);
        idList.add(2);
        idList.add(3);
        return idList;
    }

    //13-return list of names
    @GetMapping("/names")
    public List<String> names() {
        List<String> nameList = new ArrayList<>();
        nameList.add("Jumana");
        nameList.add("yara");
        nameList.add("lana");
        return nameList;
    }

    //14-return list of age
    @GetMapping("/ages")
    public List<Integer> ages() {
        List<Integer> ageList = new ArrayList<>();
        ageList.add(22);
        ageList.add(23);
        ageList.add(25);
        return ageList;
    }

    //15-return list of Type Bootcamps.
    @GetMapping("/typeOfBootcamps")
    public List<String> typeOfBootcamps() {
        List<String> bootcamps = new ArrayList<>();
        bootcamps.add("UI/UX");
        bootcamps.add("AI");
        return bootcamps;
    }
}
