package com.fpt.example01.repository;

import com.fpt.example01.entities.Product;
import java.util.List;
import java.util.Optional;

public interface IProductRepository {
    List<Product> findAll();
    Optional<Product> findById(long id);
    Product create(String name, long price);
    Optional<Product> update(Product product);
    boolean deleteById(long id);
}
