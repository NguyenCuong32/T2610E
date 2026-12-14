package com.fpt.example01.services;

import com.fpt.example01.dto.ProductRequest;
import com.fpt.example01.entities.Product;
import com.fpt.example01.repository.IProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class ProductServiceImpl implements IProductService {
    private final IProductRepository repository;

    public ProductServiceImpl(IProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll();
    }

    @Override
    public Product findById(long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public Product create(ProductRequest request) {
        validate(request);
        return repository.create(request.getName().strip(), request.getPrice());
    }

    @Override
    public Product update(long id, ProductRequest request) {
        validate(request);
        Product product = new Product(id, request.getName().strip(), request.getPrice());
        return repository.update(product).orElseThrow();
    }

    @Override
    public void delete(long id) {
        if (!repository.deleteById(id)) {
            throw new NoSuchElementException();
        }
    }

    private void validate(ProductRequest request) {
        if (request.getName() == null || request.getName().isBlank()) {
            throw new IllegalArgumentException("Tên sản phẩm không được để trống");
        }
        if (request.getPrice() == null || request.getPrice() < 0) {
            throw new IllegalArgumentException("Cần nhập giá từ 0 đồng trở lên");
        }
    }
}
