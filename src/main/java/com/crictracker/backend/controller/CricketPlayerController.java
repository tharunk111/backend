package com.crictracker.backend.controller;

import com.crictracker.backend.dto.request.CricketPlayerRequest;
import com.crictracker.backend.dto.response.CricketPlayerResponse;
import com.crictracker.backend.service.CricketPlayerService;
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
@RequestMapping("/api/players")
public class CricketPlayerController {

    private final CricketPlayerService cricketPlayerService;

    public CricketPlayerController(CricketPlayerService cricketPlayerService) {
        this.cricketPlayerService = cricketPlayerService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CricketPlayerResponse createPlayer(@Valid @RequestBody CricketPlayerRequest request) {
        return cricketPlayerService.createPlayer(request);
    }

    @GetMapping
    public List<CricketPlayerResponse> getAllPlayers() {
        return cricketPlayerService.getAllPlayers();
    }

    @GetMapping("/{id}")
    public CricketPlayerResponse getPlayerById(@PathVariable Long id) {
        return cricketPlayerService.getPlayerById(id);
    }

    @PutMapping("/{id}")
    public CricketPlayerResponse updatePlayer(@PathVariable Long id, @Valid @RequestBody CricketPlayerRequest request) {
        return cricketPlayerService.updatePlayer(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlayer(@PathVariable Long id) {
        cricketPlayerService.deletePlayer(id);
    }
}
