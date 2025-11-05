package org.app.expensetracker.Controllers;

import org.app.expensetracker.DTOs.CategoryRequest;
import org.app.expensetracker.DTOs.CategoryResponse;
import org.app.expensetracker.models.Category;
import org.app.expensetracker.models.User;
import org.app.expensetracker.services.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/category")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<CategoryResponse> getUserCategories(@AuthenticationPrincipal User user) {
        return categoryService.getCategoriesForUser(user);
    }

    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(@RequestBody CategoryRequest categoryRequest,
                                                           @AuthenticationPrincipal User user) {

        CategoryResponse savedCategory = categoryService.saveUserCategory(categoryRequest, user);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
    }
}
