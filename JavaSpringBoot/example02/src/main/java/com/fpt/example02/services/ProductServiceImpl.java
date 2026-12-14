package com.fpt.example02.services;

import com.fpt.example02.dto.ProductRequest;
import com.fpt.example02.entities.Product;
import java.util.List;
import com.fpt.example02.repository.IShopRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements IProductService {
    private final IShopRepository repository;

    public ProductServiceImpl(IShopRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Product> findAll(Long categoryId, String keyword) {
        return repository.read().getProducts().stream()
                .filter(p -> categoryId == null || p.getCategoryId() == categoryId)
                .filter(p -> keyword == null || p.getName().toLowerCase().contains(keyword.strip().toLowerCase()))
                .toList();
    }

    @Override
    public Product findById(long id) {
        return ShopLookup.product(repository.read(), id);
    }

    @Override
    public Product create(ProductRequest request) {
        return repository.update(shop -> {
            long id = shop.getProducts().stream().mapToLong(Product::getId).max().orElse(0) + 1;
            String name = ShopLookup.required(request.getName(), "Tên");
            ShopLookup.category(shop, request.getCategoryId());
            if (request.getPrice() == null || request.getPrice() < 0
                    || request.getStock() == null || request.getStock() < 0) {
                throw new IllegalArgumentException("Cần nhập giá và tồn kho không âm");
            }
            Product item = new Product(id, name, request.getPrice(), request.getStock(), request.getCategoryId());
            shop.getProducts().add(item);
            return item;
        });
    }

    @Override
    public Product update(long id, ProductRequest request) {
        return repository.update(shop -> {
            Product item = ShopLookup.product(shop, id);
            String name = ShopLookup.required(request.getName(), "Tên");
            ShopLookup.category(shop, request.getCategoryId());
            if (request.getPrice() == null || request.getPrice() < 0
                    || request.getStock() == null || request.getStock() < 0) {
                throw new IllegalArgumentException("Cần nhập giá và tồn kho không âm");
            }
            item.setName(name);
            item.setPrice(request.getPrice());
            item.setStock(request.getStock());
            item.setCategoryId(request.getCategoryId());
            return item;
        });
    }

    @Override
    public void delete(long id) {
        repository.update(shop -> {
            Product item = ShopLookup.product(shop, id);
            if (shop.getOrders().stream().flatMap(o -> o.getItems().stream())
                    .anyMatch(orderItem -> orderItem.getProductId() == id)) {
                throw new IllegalStateException("Dữ liệu đang được sử dụng, không thể xóa");
            }
            return shop.getProducts().remove(item);
        });
    }
}
