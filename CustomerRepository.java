
package com.example.retailorder.controller;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.retailorder.model.Category;
import com.example.retailorder.service.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController{

private final CategoryService service;
public CategoryController(CategoryService s){service=s;}

@GetMapping
public List<Category> all(){return service.getAll();}

@PostMapping
public Category create(@RequestBody Category c){return service.save(c);}
}
