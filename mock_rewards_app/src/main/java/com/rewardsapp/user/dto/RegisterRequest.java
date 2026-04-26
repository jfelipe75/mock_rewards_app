package com.rewardsapp.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;


import java.time.LocalDate;

// DTO class for user registration request
// we avoid using the User entity directly in the controller to decouple the API layer from the persistence layer
public record RegisterRequest(

        @NotBlank(message = "Username is required")
        @Size(min = 6, max = 20, message = "Username must be between 6 and 20 chars")
        String username,

        @NotBlank(message = "Password is required")
        @Size(min = 8, message = "Password must be at least 8 characters")
        String password,

        @NotBlank(message = "First name is required")
        String firstName,

        @NotBlank(message = "Last name is required")
        String lastName,

        @Email
        @NotBlank(message = "Email is required")
        String email,

        @NotNull(message = "Date of birth is required")
        LocalDate dob

) {}