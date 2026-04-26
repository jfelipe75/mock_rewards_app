package com.rewardsapp.user.dto;

import java.time.LocalDate;

public record UserResponse(String username, String firstName, String lastName, String email, LocalDate dob,
                           int rewardPoints) {
}
