package com.example.retailorder.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.retailorder.model.Order;
import com.example.retailorder.service.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service){
        this.service = service;
    }

    @PostMapping
    public Order create(@RequestBody Map<String,Object> body){

        Long customerId =
                Long.valueOf(body.get("customerId").toString());

        List<Map<String,Integer>> items =
                (List<Map<String,Integer>>) body.get("items");

        return service.createOrder(customerId, items);
    }

    @GetMapping
    public List<Order> all(){
        return service.getAll();
    }
}
