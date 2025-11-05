package org.app.expensetracker.DTOs;

import java.math.BigDecimal;

public record ExpenseRequest (
        String title,
        BigDecimal amount,
        Long categoryId
) {

}
