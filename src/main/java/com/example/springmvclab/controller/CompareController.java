package com.example.springmvclab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CompareController {

    // Return view HTML
    @GetMapping("/test/view")
    public String testView(Model model) {
        model.addAttribute("message", "Ini dari @Controller");
        return "test";
    }

    // Return text langsung
    @GetMapping("/test/text")
    @ResponseBody
    public String testText() {
        return "Ini dari @Controller + @ResponseBody → text langsung";
    }
}