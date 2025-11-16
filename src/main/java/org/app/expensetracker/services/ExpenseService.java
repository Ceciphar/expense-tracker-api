package org.app.expensetracker.services;

import org.app.expensetracker.DTOs.ExpenseRequest;
import org.app.expensetracker.models.Expense;
import org.app.expensetracker.models.User;
import org.app.expensetracker.repositories.ExpenseRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final ModelMapper modelMapper;
    private final CategoryService categoryService;

    public ExpenseService(ExpenseRepository expenseRepository,
                          ModelMapper modelMapper,
                          CategoryService categoryService) {
        this.expenseRepository = expenseRepository;
        this.modelMapper = modelMapper;
        this.categoryService = categoryService;
    }

    public List<Expense> getAllExpensesForUser(User user) {
        return expenseRepository.findByUser(user);
    }

    public Expense createExpense(ExpenseRequest expenseRequest, User user) {

        // Get and set information from DTO
        Expense expense = modelMapper.map(expenseRequest, Expense.class);
        expense.setUser(user);
        expense.setCategory(categoryService.getCategoryById(expenseRequest.categoryId()));
        return expenseRepository.save(expense);
    }
}
