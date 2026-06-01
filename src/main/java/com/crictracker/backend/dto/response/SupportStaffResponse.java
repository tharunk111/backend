package com.crictracker.backend.dto.response;

public record SupportStaffResponse(
        Long id,
        String supportStaffName,
        String role,
        Integer experience,
        String details,
        Long teamId,
        String teamName
) {
}
