package com.crictracker.backend.dto.response;

import java.util.List;

public record CricketTeamResponse(
        Long id,
        String teamName,
        List<CricketPlayerResponse> players,
        List<CoachingStaffResponse> coachingStaff,
        List<SupportStaffResponse> supportStaff
) {
}
