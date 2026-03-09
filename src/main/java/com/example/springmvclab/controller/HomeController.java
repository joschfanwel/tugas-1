package com.example.springmvclab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

 @GetMapping("/")
 public String home(Model model){

  model.addAttribute("title","Spring MVC Lab");
  model.addAttribute("description","MVC Pattern Demo");

  return "home";
 }

}