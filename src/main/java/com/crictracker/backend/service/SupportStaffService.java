package com.crictracker.backend.service;

import com.crictracker.backend.dto.request.SupportStaffRequest;
import com.crictracker.backend.dto.response.SupportStaffResponse;
import com.crictracker.backend.entity.CricketTeam;
import com.crictracker.backend.entity.SupportStaff;
import com.crictracker.backend.exception.ResourceNotFoundException;
import com.crictracker.backend.repository.SupportStaffRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SupportStaffService {

    private final SupportStaffRepository supportStaffRepository;
    private final CricketTeamService cricketTeamService;
    private final MapperService mapperService;

    public SupportStaffService(
            SupportStaffRepository supportStaffRepository,
            CricketTeamService cricketTeamService,
            MapperService mapperService
    ) {
        this.supportStaffRepository = supportStaffRepository;
        this.cricketTeamService = cricketTeamService;
        this.mapperService = mapperService;
    }

    public SupportStaffResponse createStaff(SupportStaffRequest request) {
        SupportStaff staff = new SupportStaff();
        applyRequest(staff, request);
        return mapperService.toSupportStaffResponse(supportStaffRepository.save(staff));
    }

    @Transactional(readOnly = true)
    public List<SupportStaffResponse> getAllStaff() {
        return supportStaffRepository.findAll().stream()
                .map(mapperService::toSupportStaffResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public SupportStaffResponse getStaffById(Long id) {
        return mapperService.toSupportStaffResponse(findStaffEntity(id));
    }

    public SupportStaffResponse updateStaff(Long id, SupportStaffRequest request) {
        SupportStaff staff = findStaffEntity(id);
        applyRequest(staff, request);
        return mapperService.toSupportStaffResponse(supportStaffRepository.save(staff));
    }

    public void deleteStaff(Long id) {
        SupportStaff staff = findStaffEntity(id);
        supportStaffRepository.delete(staff);
    }

    private SupportStaff findStaffEntity(Long id) {
        return supportStaffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Support staff not found with id: " + id));
    }

    private void applyRequest(SupportStaff staff, SupportStaffRequest request) {
        CricketTeam team = cricketTeamService.findTeamEntity(request.teamId());
        staff.setSupportStaffName(request.supportStaffName());
        staff.setRole(request.role());
        staff.setExperience(request.experience());
        staff.setDetails(request.details());
        staff.setTeam(team);
    }
}
