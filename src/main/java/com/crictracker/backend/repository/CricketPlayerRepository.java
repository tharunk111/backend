package com.crictracker.backend.repository;

import com.crictracker.backend.entity.CricketPlayer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CricketPlayerRepository extends JpaRepository<CricketPlayer, Long> {
}
