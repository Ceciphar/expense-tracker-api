package org.app.expensetracker.DTOs;

public record UserRequest(
        String name,
        String username,
        String password
) {
}
