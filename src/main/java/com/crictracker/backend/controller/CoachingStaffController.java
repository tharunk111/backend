package com.crictracker.backend.controller;

import com.crictracker.backend.dto.request.CoachingStaffRequest;
import com.crictracker.backend.dto.response.CoachingStaffResponse;
import com.crictracker.backend.service.CoachingStaffService;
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
@RequestMapping("/api/coaching-staff")
public class CoachingStaffController {

    private final CoachingStaffService coachingStaffService;

    public CoachingStaffController(CoachingStaffService coachingStaffService) {
        this.coachingStaffService = coachingStaffService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CoachingStaffResponse createStaff(@Valid @RequestBody CoachingStaffRequest request) {
        return coachingStaffService.createStaff(request);
    }

    @GetMapping
    public List<CoachingStaffResponse> getAllStaff() {
        return coachingStaffService.getAllStaff();
    }

    @GetMapping("/{id}")
    public CoachingStaffResponse getStaffById(@PathVariable Long id) {
        return coachingStaffService.getStaffById(id);
    }

    @PutMapping("/{id}")
    public CoachingStaffResponse updateStaff(@PathVariable Long id, @Valid @RequestBody CoachingStaffRequest request) {
        return coachingStaffService.updateStaff(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStaff(@PathVariable Long id) {
        coachingStaffService.deleteStaff(id);
    }
}
