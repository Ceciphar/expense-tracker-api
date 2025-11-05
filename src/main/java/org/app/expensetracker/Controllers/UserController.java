package org.app.expensetracker.Controllers;

import org.apache.coyote.Response;
import org.app.expensetracker.DTOs.UserRequest;
import org.app.expensetracker.models.User;
import org.app.expensetracker.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody UserRequest userRequest) {
        User savedUser = userService.registerUser(userRequest.name(), userRequest.username(), userRequest.password());
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

}
