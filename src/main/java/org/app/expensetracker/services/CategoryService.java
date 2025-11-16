package org.app.expensetracker.services;

import org.app.expensetracker.DTOs.CategoryRequest;
import org.app.expensetracker.DTOs.CategoryResponse;
import org.app.expensetracker.Exceptions.ResourceNotFoundException;
import org.app.expensetracker.models.Category;
import org.app.expensetracker.models.User;
import org.app.expensetracker.repositories.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ModelMapper modelMapper;

    public CategoryService(CategoryRepository categoryRepository,
                           ModelMapper modelMapper) {
        this.categoryRepository = categoryRepository;
        this.modelMapper = modelMapper;
    }

    public List<CategoryResponse> getCategoriesForUser(User user) {
        List<Category> categories = categoryRepository.findByUser(user);

        return categories.stream().map(category -> modelMapper.map(category, CategoryResponse.class)).toList();
    }

    public CategoryResponse saveUserCategory(CategoryRequest request, User user) {

        // Get title from DTO
        Category category = modelMapper.map(request, Category.class);
        // Get user from spring security
        category.setUser(user);

        Category savedCategory = categoryRepository.save(category);

        return modelMapper.map(savedCategory, CategoryResponse.class);
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }
}
