package com.nie.csd.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import com.nie.csd.models.Products;
import com.nie.csd.services.ProductService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public List<Products> getAllProducts() {
        return service.getAllProducts();
    }
    @GetMapping("/products/{id}")
        public Products getProductById(@PathVariable("id") String id) {
            return service.getProductById(id);
        }
    @PostMapping("/products")
        public Products addProduct(@RequestBody Products products) {
        return service.addProduct(products);
    }
}