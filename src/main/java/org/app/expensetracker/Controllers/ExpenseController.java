package org.app.expensetracker.Controllers;


import org.app.expensetracker.DTOs.ExpenseRequest;
import org.app.expensetracker.models.Expense;
import org.app.expensetracker.models.User;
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

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @GetMapping
    public List<Expense> getAllUserExpense(@AuthenticationPrincipal User user) {
        return expenseService.getAllExpensesForUser(user);
    }

    @PostMapping
    public ResponseEntity<Expense> createExpense(@RequestBody ExpenseRequest expenseRequest,
                                                @AuthenticationPrincipal User user) {



        Expense savedExpense = expenseService.createExpense(expenseRequest, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedExpense);

    }

}
