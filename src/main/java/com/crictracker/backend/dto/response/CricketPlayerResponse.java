package com.crictracker.backend.dto.response;

public record CricketPlayerResponse(
        Long id,
        String playerName,
        Integer age,
        Integer runsScored,
        Double average,
        Double strikeRate,
        Long teamId,
        String teamName
) {
}
