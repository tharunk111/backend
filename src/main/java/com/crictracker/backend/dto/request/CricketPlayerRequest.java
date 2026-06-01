package com.crictracker.backend.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CricketPlayerRequest(
        @NotBlank(message = "Player name is required")
        @Size(max = 100, message = "Player name must be at most 100 characters")
        String playerName,

        @NotNull(message = "Age is required")
        @Min(value = 0, message = "Age must be zero or greater")
        Integer age,

        @NotNull(message = "Runs scored is required")
        @Min(value = 0, message = "Runs scored must be zero or greater")
        Integer runsScored,

        @NotNull(message = "Average is required")
        @DecimalMin(value = "0.0", inclusive = true, message = "Average must be zero or greater")
        Double average,

        @NotNull(message = "Strike rate is required")
        @DecimalMin(value = "0.0", inclusive = true, message = "Strike rate must be zero or greater")
        Double strikeRate,

        @NotNull(message = "Team id is required")
        Long teamId
) {
}
