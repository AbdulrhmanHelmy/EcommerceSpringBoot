package com.ecommerce.Service;

import com.ecommerce.DTO.ProductDTO;
import com.ecommerce.Exeption.ResourceNotFound;
import com.ecommerce.Model.Category;
import com.ecommerce.Model.Product;
import com.ecommerce.Repository.CategoryRepository;
import com.ecommerce.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class ProductService {
    ProductRepository productRepository;
    CategoryRepository categoryRepository;
    @Autowired
    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository=categoryRepository;
    }

    public Product addProduct(ProductDTO productDto){
        System.out.println(productDto);
        Optional<Category> c=categoryRepository.findByName(productDto.getCategoryName());
        if (c.isPresent()){
            return productRepository.save(new Product(productDto.getName(),productDto.getDescription(),productDto.getPrice(),c.get()));
        }
        else throw new ResourceNotFound("Category not found: " + productDto.getCategoryName());

    }

   public List<Product> getAllProducts(){
       return productRepository.findAll();
    }



}
