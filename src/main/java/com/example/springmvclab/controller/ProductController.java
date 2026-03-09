package com.example.springmvclab.controller;

import com.example.springmvclab.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

 private final ProductService service;

 public ProductController(ProductService service){
  this.service = service;
 }

 @GetMapping
 public String list(Model model){

  model.addAttribute("products",service.findAll());
  model.addAttribute("title","Daftar Produk");

  return "product/list";
 }

 @GetMapping("/{id}")
 public String detail(@PathVariable Long id, Model model){

  service.findById(id).ifPresent(p -> model.addAttribute("product",p));

  return "product/detail";
 }

 @GetMapping("/category/{name}")
 public String category(@PathVariable String name, Model model){

  model.addAttribute("products",service.findByCategory(name));
  model.addAttribute("title","Kategori "+name);

  return "product/list";
 }

 @GetMapping("/search")
 public String search(@RequestParam String keyword, Model model){

  model.addAttribute("products",service.search(keyword));
  model.addAttribute("title","Search "+keyword);

  return "product/list";
 }

}