package com.rewardsapp.user;

import com.rewardsapp.user.dto.RegisterRequest;
import com.rewardsapp.user.dto.UserResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }
    @Transactional // run this as a single unit of work, ensuring data integrity
    public UserResponse registerUser(RegisterRequest request) {
        // check if user already exists
        if (repository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username is already taken");
        }

        if (repository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("Email is already registered");
        }

        // Add business logic here, such as validating input, checking for existing users, etc.
        String encodedPassword = passwordEncoder.encode(request.password());

        User user = new User(request.username(), encodedPassword, request.firstName(), request.lastName(),
                request.email(), request.dob());
        User savedUser = repository.save(user);
        return new UserResponse(savedUser.getUsername(), savedUser.getFirstName(),
                savedUser.getLastName(), savedUser.getEmail(), savedUser.getDob(),
                savedUser.getRewardPoints());
    }
}
