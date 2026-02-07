package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/student")
public class Student {

    @GetMapping("/details/{name}/{age}/{gender}")
    public String showDetails(
            @PathVariable String name,
            @PathVariable int age,
            @PathVariable String gender,
            Model model) {

        model.addAttribute("name", name);
        model.addAttribute("age", age);
        model.addAttribute("gender", gender);

        return "details"; 
    }
}