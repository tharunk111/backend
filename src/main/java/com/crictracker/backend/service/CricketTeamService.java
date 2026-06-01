package com.crictracker.backend.service;

import com.crictracker.backend.dto.request.CricketTeamRequest;
import com.crictracker.backend.dto.response.CricketTeamResponse;
import com.crictracker.backend.entity.CricketTeam;
import com.crictracker.backend.exception.ResourceNotFoundException;
import com.crictracker.backend.repository.CricketTeamRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CricketTeamService {

    private final CricketTeamRepository cricketTeamRepository;
    private final MapperService mapperService;

    public CricketTeamService(CricketTeamRepository cricketTeamRepository, MapperService mapperService) {
        this.cricketTeamRepository = cricketTeamRepository;
        this.mapperService = mapperService;
    }

    public CricketTeamResponse createTeam(CricketTeamRequest request) {
        CricketTeam team = new CricketTeam();
        team.setTeamName(request.teamName());
        return mapperService.toTeamResponse(cricketTeamRepository.save(team));
    }

    @Transactional(readOnly = true)
    public List<CricketTeamResponse> getAllTeams() {
        return cricketTeamRepository.findAll().stream()
                .map(mapperService::toTeamResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CricketTeamResponse getTeamById(Long id) {
        return mapperService.toTeamResponse(findTeamEntity(id));
    }

    public CricketTeamResponse updateTeam(Long id, CricketTeamRequest request) {
        CricketTeam team = findTeamEntity(id);
        team.setTeamName(request.teamName());
        return mapperService.toTeamResponse(cricketTeamRepository.save(team));
    }

    public void deleteTeam(Long id) {
        CricketTeam team = findTeamEntity(id);
        cricketTeamRepository.delete(team);
    }

    public CricketTeam findTeamEntity(Long id) {
        return cricketTeamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cricket team not found with id: " + id));
    }
}
