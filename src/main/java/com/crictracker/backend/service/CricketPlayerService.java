package com.crictracker.backend.service;

import com.crictracker.backend.dto.request.CricketPlayerRequest;
import com.crictracker.backend.dto.response.CricketPlayerResponse;
import com.crictracker.backend.entity.CricketPlayer;
import com.crictracker.backend.entity.CricketTeam;
import com.crictracker.backend.exception.ResourceNotFoundException;
import com.crictracker.backend.repository.CricketPlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CricketPlayerService {

    private final CricketPlayerRepository cricketPlayerRepository;
    private final CricketTeamService cricketTeamService;
    private final MapperService mapperService;

    public CricketPlayerService(
            CricketPlayerRepository cricketPlayerRepository,
            CricketTeamService cricketTeamService,
            MapperService mapperService
    ) {
        this.cricketPlayerRepository = cricketPlayerRepository;
        this.cricketTeamService = cricketTeamService;
        this.mapperService = mapperService;
    }

    public CricketPlayerResponse createPlayer(CricketPlayerRequest request) {
        CricketPlayer player = new CricketPlayer();
        applyRequest(player, request);
        return mapperService.toPlayerResponse(cricketPlayerRepository.save(player));
    }

    @Transactional(readOnly = true)
    public List<CricketPlayerResponse> getAllPlayers() {
        return cricketPlayerRepository.findAll().stream()
                .map(mapperService::toPlayerResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CricketPlayerResponse getPlayerById(Long id) {
        return mapperService.toPlayerResponse(findPlayerEntity(id));
    }

    public CricketPlayerResponse updatePlayer(Long id, CricketPlayerRequest request) {
        CricketPlayer player = findPlayerEntity(id);
        applyRequest(player, request);
        return mapperService.toPlayerResponse(cricketPlayerRepository.save(player));
    }

    public void deletePlayer(Long id) {
        CricketPlayer player = findPlayerEntity(id);
        cricketPlayerRepository.delete(player);
    }

    private CricketPlayer findPlayerEntity(Long id) {
        return cricketPlayerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cricket player not found with id: " + id));
    }

    private void applyRequest(CricketPlayer player, CricketPlayerRequest request) {
        CricketTeam team = cricketTeamService.findTeamEntity(request.teamId());
        player.setPlayerName(request.playerName());
        player.setAge(request.age());
        player.setRunsScored(request.runsScored());
        player.setAverage(request.average());
        player.setStrikeRate(request.strikeRate());
        player.setTeam(team);
    }
}
