package org.app.expensetracker.repositories;

import org.app.expensetracker.models.Category;
import org.app.expensetracker.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByUser(User user);
}
