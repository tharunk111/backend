package com.crictracker.backend.controller;

import com.crictracker.backend.dto.request.SupportStaffRequest;
import com.crictracker.backend.dto.response.SupportStaffResponse;
import com.crictracker.backend.service.SupportStaffService;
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
@RequestMapping("/api/support-staff")
public class SupportStaffController {

    private final SupportStaffService supportStaffService;

    public SupportStaffController(SupportStaffService supportStaffService) {
        this.supportStaffService = supportStaffService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SupportStaffResponse createStaff(@Valid @RequestBody SupportStaffRequest request) {
        return supportStaffService.createStaff(request);
    }

    @GetMapping
    public List<SupportStaffResponse> getAllStaff() {
        return supportStaffService.getAllStaff();
    }

    @GetMapping("/{id}")
    public SupportStaffResponse getStaffById(@PathVariable Long id) {
        return supportStaffService.getStaffById(id);
    }

    @PutMapping("/{id}")
    public SupportStaffResponse updateStaff(@PathVariable Long id, @Valid @RequestBody SupportStaffRequest request) {
        return supportStaffService.updateStaff(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStaff(@PathVariable Long id) {
        supportStaffService.deleteStaff(id);
    }
}
