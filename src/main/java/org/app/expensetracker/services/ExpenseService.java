package org.app.expensetracker.services;

import org.app.expensetracker.models.Category;
import org.app.expensetracker.models.Expense;
import org.app.expensetracker.models.User;
import org.app.expensetracker.repositories.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public List<Expense> getAllExpensesForUser(User user) {
        return expenseRepository.findByUser(user);
    }

    public Expense saveExpense(Expense expense) {

        return expenseRepository.save(expense);
    }
}
