package com.crictracker.backend.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CoachingStaffRequest(
        @NotBlank(message = "Coach name is required")
        @Size(max = 100, message = "Coach name must be at most 100 characters")
        String coachName,

        @NotBlank(message = "Role is required")
        @Size(max = 80, message = "Role must be at most 80 characters")
        String role,

        @NotNull(message = "Experience is required")
        @Min(value = 0, message = "Experience must be zero or greater")
        Integer experience,

        @NotNull(message = "Trophies as coach is required")
        @Min(value = 0, message = "Trophies as coach must be zero or greater")
        Integer trophiesAsCoach,

        @NotNull(message = "Team id is required")
        Long teamId
) {
}
