package com.example.creatorstore.controllers;

import com.example.creatorstore.entities.Product;
import com.example.creatorstore.services.ProductServices;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductServices productServices;

    @PostMapping
    public Product createProduct(@Valid @RequestBody Product product){
        return productServices.createProduct(product);
    }
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @Valid @RequestBody Product product){
        return productServices.updateProduct(id, product);
    }
    @GetMapping
    public List<Product> getProducts() {
        return productServices.getProducts();
    }
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        return productServices.getProductById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productServices.deleteProduct(id);
    }
}
