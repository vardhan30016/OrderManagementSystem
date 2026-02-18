
package com.example.retailorder.service;
import java.util.*;
import org.springframework.stereotype.Service;
import com.example.retailorder.repository.CategoryRepository;
import com.example.retailorder.model.Category;

@Service
public class CategoryService{
private final CategoryRepository repo;
public CategoryService(CategoryRepository r){repo=r;}

public List<Category> getAll(){return repo.findAll();}
public Category save(Category c){return repo.save(c);}
public Category get(Long id){return repo.findById(id).orElseThrow();}
public void delete(Long id){repo.deleteById(id);}
}
