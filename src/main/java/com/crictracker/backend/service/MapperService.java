package com.crictracker.backend.service;

import com.crictracker.backend.dto.response.CoachingStaffResponse;
import com.crictracker.backend.dto.response.CricketPlayerResponse;
import com.crictracker.backend.dto.response.CricketTeamResponse;
import com.crictracker.backend.dto.response.SupportStaffResponse;
import com.crictracker.backend.entity.CoachingStaff;
import com.crictracker.backend.entity.CricketPlayer;
import com.crictracker.backend.entity.CricketTeam;
import com.crictracker.backend.entity.SupportStaff;
import org.springframework.stereotype.Service;

@Service
public class MapperService {

    public CricketPlayerResponse toPlayerResponse(CricketPlayer player) {
        return new CricketPlayerResponse(
                player.getId(),
                player.getPlayerName(),
                player.getAge(),
                player.getRunsScored(),
                player.getAverage(),
                player.getStrikeRate(),
                player.getTeam().getId(),
                player.getTeam().getTeamName()
        );
    }

    public CoachingStaffResponse toCoachingStaffResponse(CoachingStaff staff) {
        return new CoachingStaffResponse(
                staff.getId(),
                staff.getCoachName(),
                staff.getRole(),
                staff.getExperience(),
                staff.getTrophiesAsCoach(),
                staff.getTeam().getId(),
                staff.getTeam().getTeamName()
        );
    }

    public SupportStaffResponse toSupportStaffResponse(SupportStaff staff) {
        return new SupportStaffResponse(
                staff.getId(),
                staff.getSupportStaffName(),
                staff.getRole(),
                staff.getExperience(),
                staff.getDetails(),
                staff.getTeam().getId(),
                staff.getTeam().getTeamName()
        );
    }

    public CricketTeamResponse toTeamResponse(CricketTeam team) {
        return new CricketTeamResponse(
                team.getId(),
                team.getTeamName(),
                team.getPlayers().stream().map(this::toPlayerResponse).toList(),
                team.getCoachingStaff().stream().map(this::toCoachingStaffResponse).toList(),
                team.getSupportStaff().stream().map(this::toSupportStaffResponse).toList()
        );
    }
}
