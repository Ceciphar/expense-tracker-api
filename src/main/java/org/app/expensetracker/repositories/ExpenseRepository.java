package org.app.expensetracker.repositories;

import org.app.expensetracker.models.Expense;
import org.app.expensetracker.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUser(User user);
}
