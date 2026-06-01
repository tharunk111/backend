package com.crictracker.backend.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SupportStaffRequest(
        @NotBlank(message = "Support staff name is required")
        @Size(max = 100, message = "Support staff name must be at most 100 characters")
        String supportStaffName,

        @NotBlank(message = "Role is required")
        @Size(max = 80, message = "Role must be at most 80 characters")
        String role,

        @NotNull(message = "Experience is required")
        @Min(value = 0, message = "Experience must be zero or greater")
        Integer experience,

        @Size(max = 255, message = "Details must be at most 255 characters")
        String details,

        @NotNull(message = "Team id is required")
        Long teamId
) {
}
