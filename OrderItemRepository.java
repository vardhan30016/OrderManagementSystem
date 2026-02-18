package com.example.retailorder.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.retailorder.model.Customer;
import com.example.retailorder.repository.CustomerRepository;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository repo;

    public CustomerController(CustomerRepository repo){
        this.repo = repo;
    }

    @GetMapping
    public List<Customer> getAll(){
        return repo.findAll();
    }

    @PostMapping
    public Customer create(@RequestBody Customer c){
        return repo.save(c);
    }

    @GetMapping("/{id}")
    public Customer get(@PathVariable Long id){
        return repo.findById(id).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        repo.deleteById(id);
    }
}
