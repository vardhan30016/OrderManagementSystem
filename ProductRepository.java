
package com.example.retailorder.controller;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.retailorder.model.Product;
import com.example.retailorder.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController{

private final ProductService service;
public ProductController(ProductService s){service=s;}

@GetMapping
public List<Product> all(){return service.getAll();}

@GetMapping("/{id}")
public Product one(@PathVariable Long id){return service.get(id);}

@PostMapping
public Product create(@RequestBody Product p){return service.save(p);}

@DeleteMapping("/{id}")
public void delete(@PathVariable Long id){service.delete(id);}
}
