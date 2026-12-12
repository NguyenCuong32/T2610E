package com.fpt.minishop.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fpt.minishop.entities.ProductEntity;

@RestController
public class HomeController {
    @GetMapping("/products")
    public List<ProductEntity> getProducts() {
        List<ProductEntity> products = new ArrayList<>();
        products.add(new ProductEntity("Product 1", 10.99));
        products.add(new ProductEntity("Product 2", 19.99));
        products.add(new ProductEntity("Product 3", 5.49));
        return products;
    }
}
