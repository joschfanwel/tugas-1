package com.example.springmvclab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ParamController {

 @GetMapping("/greet")
 public String greet(@RequestParam(defaultValue="Mahasiswa") String name, Model model) {
  model.addAttribute("greeting", "Halo " + name);
  return "greet";
 }

 @GetMapping("/greet/{name}")
 public String greetPath(@PathVariable String name, Model model) {
  model.addAttribute("greeting", "Halo " + name);
  return "greet";
 }
}