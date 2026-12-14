package com.fpt.example02.services;

import com.fpt.example02.dto.ProductRequest;
import com.fpt.example02.entities.Product;
import java.util.List;

public interface IProductService {
    List<Product> findAll(Long categoryId, String keyword);
    Product findById(long id);
    Product create(ProductRequest request);
    Product update(long id, ProductRequest request);
    void delete(long id);
}
