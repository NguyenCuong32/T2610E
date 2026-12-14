package com.fpt.example01.services;

import com.fpt.example01.dto.ProductRequest;
import com.fpt.example01.entities.Product;

import java.util.List;

public interface IProductService {
    List<Product> findAll();
    Product findById(long id);
    Product create(ProductRequest request);
    Product update(long id, ProductRequest request);
    void delete(long id);
}
