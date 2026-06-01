package com.crictracker.backend.dto.response;

public record CoachingStaffResponse(
        Long id,
        String coachName,
        String role,
        Integer experience,
        Integer trophiesAsCoach,
        Long teamId,
        String teamName
) {
}
