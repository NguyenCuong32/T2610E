package com.fpt.example02.services;

import com.fpt.example02.dto.CategoryRequest;
import com.fpt.example02.entities.Category;
import java.util.List;
import com.fpt.example02.repository.IShopRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoryServiceImpl implements ICategoryService {
    private final IShopRepository repository;

    public CategoryServiceImpl(IShopRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Category> findAll() {
        return repository.read().getCategories();
    }

    @Override
    public Category findById(long id) {
        return ShopLookup.category(repository.read(), id);
    }

    @Override
    public Category create(CategoryRequest request) {
        return repository.update(shop -> {
            long id = shop.getCategories().stream().mapToLong(Category::getId).max().orElse(0) + 1;
            String name = ShopLookup.required(request.getName(), "Tên");
            if (shop.getCategories().stream().anyMatch(c -> c.getId() != id && c.getName().equalsIgnoreCase(name))) {
                throw new IllegalStateException("Tên danh mục đã tồn tại");
            }
            Category item = new Category(id, name);
            shop.getCategories().add(item);
            return item;
        });
    }

    @Override
    public Category update(long id, CategoryRequest request) {
        return repository.update(shop -> {
            Category item = ShopLookup.category(shop, id);
            String name = ShopLookup.required(request.getName(), "Tên");
            if (shop.getCategories().stream().anyMatch(c -> c.getId() != id && c.getName().equalsIgnoreCase(name))) {
                throw new IllegalStateException("Tên danh mục đã tồn tại");
            }
            item.setName(name);
            return item;
        });
    }

    @Override
    public void delete(long id) {
        repository.update(shop -> {
            Category item = ShopLookup.category(shop, id);
            if (shop.getProducts().stream().anyMatch(p -> p.getCategoryId() == id)) {
                throw new IllegalStateException("Dữ liệu đang được sử dụng, không thể xóa");
            }
            return shop.getCategories().remove(item);
        });
    }
}
