package com.fpt.example02.services;

import com.fpt.example02.dto.CategoryRequest;
import com.fpt.example02.entities.Category;
import java.util.List;

public interface ICategoryService {
    List<Category> findAll();
    Category findById(long id);
    Category create(CategoryRequest request);
    Category update(long id, CategoryRequest request);
    void delete(long id);
}
