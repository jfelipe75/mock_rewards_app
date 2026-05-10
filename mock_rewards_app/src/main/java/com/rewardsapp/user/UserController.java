package com.rewardsapp.user;

import com.rewardsapp.user.dto.LogInRequest;
import com.rewardsapp.user.dto.RegisterRequest;
import com.rewardsapp.user.dto.UserResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/users/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse registerUser(@Valid @RequestBody RegisterRequest request) {
        return service.registerUser(request);
    }

    @PostMapping("/users/register")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse logInUser(@Valid @RequestBody LogInRequest request) {
        return service.logInUser(request);
    }
}
