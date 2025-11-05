package org.app.expensetracker.services;

import org.app.expensetracker.models.User;
import org.app.expensetracker.repositories.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(String name, String username, String rawPassword) {
        // 1. Hash raw password
        String hashedPassed = passwordEncoder.encode(rawPassword);

        // 2. Create new user
        User user = new User();
        user.setName(name);
        user.setUsername(username);
        user.setPassword(hashedPassed);

        // saved user with hashed password to database
        return userRepository.save(user);
    }
}
