package com.ecommerce.Controller;

import com.ecommerce.Model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ecommerce.Service.categoryService;

import java.util.List;

@RestController
@RequestMapping("/c")
public class CategoryController {
    categoryService categoryService;
    @Autowired
    public CategoryController(categoryService categoryService){
        this.categoryService=categoryService;
    }

    @GetMapping()
    public List<Category> getall(){
        return categoryService.getAll();
    }
    @PostMapping
    public Category addCategory(@RequestBody Category category){
           return categoryService.addCategory(category);
    }
}
