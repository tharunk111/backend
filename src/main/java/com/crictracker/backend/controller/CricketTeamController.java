package com.crictracker.backend.controller;

import com.crictracker.backend.dto.request.CricketTeamRequest;
import com.crictracker.backend.dto.response.CricketTeamResponse;
import com.crictracker.backend.service.CricketTeamService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/teams")
public class CricketTeamController {

    private final CricketTeamService cricketTeamService;

    public CricketTeamController(CricketTeamService cricketTeamService) {
        this.cricketTeamService = cricketTeamService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CricketTeamResponse createTeam(@Valid @RequestBody CricketTeamRequest request) {
        return cricketTeamService.createTeam(request);
    }

    @GetMapping
    public List<CricketTeamResponse> getAllTeams() {
        return cricketTeamService.getAllTeams();
    }

    @GetMapping("/{id}")
    public CricketTeamResponse getTeamById(@PathVariable Long id) {
        return cricketTeamService.getTeamById(id);
    }

    @PutMapping("/{id}")
    public CricketTeamResponse updateTeam(@PathVariable Long id, @Valid @RequestBody CricketTeamRequest request) {
        return cricketTeamService.updateTeam(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeam(@PathVariable Long id) {
        cricketTeamService.deleteTeam(id);
    }
}
