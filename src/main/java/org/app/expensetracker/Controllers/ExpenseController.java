package org.app.expensetracker.Controllers;


import org.app.expensetracker.DTOs.ExpenseRequest;
import org.app.expensetracker.models.Category;
import org.app.expensetracker.models.Expense;
import org.app.expensetracker.models.User;
import org.app.expensetracker.repositories.ExpenseRepository;
import org.app.expensetracker.services.CategoryService;
import org.app.expensetracker.services.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/expense")
public class ExpenseController {

    private final ExpenseService expenseService;
    private final CategoryService categoryService;

    public ExpenseController(ExpenseService expenseService,
                             CategoryService categoryService) {
        this.expenseService = expenseService;
        this.categoryService = categoryService;
    }

    @GetMapping
    public List<Expense> getAllUserExpense(@AuthenticationPrincipal User user) {
        return expenseService.getAllExpensesForUser(user);
    }

    @PostMapping
    public ResponseEntity<Expense> createExpense(@RequestBody ExpenseRequest expenseRequest,
                                                @AuthenticationPrincipal User user) {

        // Get and set information from DTO
        Expense expense = new Expense();
        expense.setTitle(expenseRequest.title());
        expense.setAmount(expenseRequest.amount());
        expense.setUser(user);

        expense.setCategory(categoryService.getCategoryById(expenseRequest.categoryId()));

        Expense savedExpense = expenseService.saveExpense(expense);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedExpense);

    }

}
