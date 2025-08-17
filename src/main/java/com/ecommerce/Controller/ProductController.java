package com.ecommerce.Controller;

import com.ecommerce.DTO.ProductDTO;
import com.ecommerce.Model.Product;
import com.ecommerce.Service.ProductService;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {
    ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping()
    public Product addProduct(@RequestBody ProductDTO productDTO){
       return productService.addProduct(productDTO);

    }
    @GetMapping()
    public List<Product> getAll(){
        return productService.getAllProducts() ;
    }

}
