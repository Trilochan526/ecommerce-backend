package com.jay.project.sb_ecommerce.service;

import com.jay.project.sb_ecommerce.model.Category;
import com.jay.project.sb_ecommerce.payloads.CategoryDTO;
import com.jay.project.sb_ecommerce.payloads.CategoryResponse;

public interface CategoryService {
    CategoryResponse getAllCategories(Integer pageNumber, Integer PageSize, String sortBy, String sortOrder);
    CategoryDTO createCategory(CategoryDTO CategoryDTO);

    CategoryDTO deleteCategory(Long categoryId);

    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);
}
