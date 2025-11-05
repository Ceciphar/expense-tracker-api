package org.app.expensetracker.services;

import org.app.expensetracker.DTOs.CategoryRequest;
import org.app.expensetracker.DTOs.CategoryResponse;
import org.app.expensetracker.Exceptions.ResourceNotFoundException;
import org.app.expensetracker.models.Category;
import org.app.expensetracker.models.User;
import org.app.expensetracker.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<CategoryResponse> getCategoriesForUser(User user) {
        List<Category> categories = categoryRepository.findByUser(user);

        return categories.stream().map(category -> new CategoryResponse(
                category.getId(),
                category.getTitle(),
                category.getUser().getId(),
                category.getUser().getUsername()
        )).toList();
    }

    public CategoryResponse saveUserCategory(CategoryRequest request, User user) {

        // Get title from DTO
        Category category = new Category();
        category.setTitle(request.title());
        // Get user from spring security
        category.setUser(user);

        Category savedCategory = categoryRepository.save(category);

        return new CategoryResponse(savedCategory.getId(),
                savedCategory.getTitle(),
                user.getId(),
                user.getUsername());
    }

    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }
}
