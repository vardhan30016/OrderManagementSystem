package com.example.retailorder.service;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.*;

import com.example.retailorder.model.*;
import com.example.retailorder.repository.*;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;

    public OrderService(OrderRepository orderRepo,
                        ProductRepository productRepo,
                        CustomerRepository customerRepo){
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.customerRepo = customerRepo;
    }

    public Order createOrder(Long customerId, List<Map<String,Integer>> items){

        Customer customer = customerRepo.findById(customerId).orElseThrow();

        Order order = new Order();
        order.setCustomer(customer);

        BigDecimal total = BigDecimal.ZERO;

        for(Map<String,Integer> item : items){

            Product product = productRepo.findById(
                    Long.valueOf(item.get("productId"))
            ).orElseThrow();

            int qty = item.get("quantity");

            if(product.getStockQuantity() < qty)
                throw new RuntimeException("Not enough stock");

            product.setStockQuantity(product.getStockQuantity() - qty);
            productRepo.save(product);

            OrderItem oi = new OrderItem();
            oi.setProduct(product);
            oi.setQuantity(qty);
            oi.setUnitPrice(product.getUnitPrice());

            BigDecimal lineTotal =
                    product.getUnitPrice().multiply(BigDecimal.valueOf(qty));

            oi.setLineTotal(lineTotal);

            order.addItem(oi);

            total = total.add(lineTotal);
        }

        order.setTotalAmount(total);
        order.setOrderNumber("ORD-" + System.currentTimeMillis());

        return orderRepo.save(order);
    }

    public List<Order> getAll(){
        return orderRepo.findAll();
    }
}
