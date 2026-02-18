
package com.example.retailorder.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.example.retailorder.repository.ProductRepository;
import com.example.retailorder.model.Product;

@Service
public class ProductService{
private final ProductRepository repo;
public ProductService(ProductRepository r){repo=r;}

public List<Product> getAll(){return repo.findAll();}
public Product save(Product p){return repo.save(p);}
public Product get(Long id){return repo.findById(id).orElseThrow();}
public void delete(Long id){repo.deleteById(id);}
}
