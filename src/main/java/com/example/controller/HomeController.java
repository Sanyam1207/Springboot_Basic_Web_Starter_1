package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    
    @RequestMapping("/Home")
    public String displayHomePage(Model model){
        model.addAttribute("username", "Sanyam Pandey");
        return "Home.html";
    }
}
