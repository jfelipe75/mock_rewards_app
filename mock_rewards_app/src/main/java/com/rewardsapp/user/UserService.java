package com.rewardsapp.user;

import com.rewardsapp.user.dto.LogInRequest;
import com.rewardsapp.user.dto.RegisterRequest;
import com.rewardsapp.user.dto.UserResponse;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;
import java.util.Optional;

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

        // Make sure initials are capitalized and the rest of the name is lowercase for consistency
        String formattedFirstname =
                Character.toUpperCase(request.firstName().charAt(0))
                        + request.firstName().substring(1).toLowerCase();
        String formattedLastname =
                Character.toUpperCase(request.lastName().charAt(0))
                        + request.lastName().substring(1).toLowerCase();

        // Add business logic here, such as validating input, checking for existing users, etc.
        String encodedPassword = passwordEncoder.encode(request.password());

        User user = new User(request.username(), encodedPassword, formattedFirstname, formattedLastname,
                request.email(), request.dob());
        User savedUser = repository.save(user);
        return new UserResponse(savedUser.getUsername(), savedUser.getFirstName(),
                savedUser.getLastName(), savedUser.getEmail(), savedUser.getDob(),
                savedUser.getRewardPoints());
    }

    @Transactional
    public UserResponse logInUser(LogInRequest request) {
        User user = repository.findByUsername(request.username()).orElseThrow();

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        return new UserResponse(user.getUsername(), user.getFirstName(),
                user.getLastName(), user.getEmail(), user.getDob(),
                user.getRewardPoints());
    }
}
