package org.app.expensetracker.DTOs;

public record CategoryResponse(
        Long id,
        String title,
        Long userId,
        String username
) {
}
