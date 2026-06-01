package com.crictracker.backend.repository;

import com.crictracker.backend.entity.CricketTeam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CricketTeamRepository extends JpaRepository<CricketTeam, Long> {
}
