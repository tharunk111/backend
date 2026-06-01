package com.crictracker.backend.service;

import com.crictracker.backend.dto.request.CoachingStaffRequest;
import com.crictracker.backend.dto.response.CoachingStaffResponse;
import com.crictracker.backend.entity.CoachingStaff;
import com.crictracker.backend.entity.CricketTeam;
import com.crictracker.backend.exception.ResourceNotFoundException;
import com.crictracker.backend.repository.CoachingStaffRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CoachingStaffService {

    private final CoachingStaffRepository coachingStaffRepository;
    private final CricketTeamService cricketTeamService;
    private final MapperService mapperService;

    public CoachingStaffService(
            CoachingStaffRepository coachingStaffRepository,
            CricketTeamService cricketTeamService,
            MapperService mapperService
    ) {
        this.coachingStaffRepository = coachingStaffRepository;
        this.cricketTeamService = cricketTeamService;
        this.mapperService = mapperService;
    }

    public CoachingStaffResponse createStaff(CoachingStaffRequest request) {
        CoachingStaff staff = new CoachingStaff();
        applyRequest(staff, request);
        return mapperService.toCoachingStaffResponse(coachingStaffRepository.save(staff));
    }

    @Transactional(readOnly = true)
    public List<CoachingStaffResponse> getAllStaff() {
        return coachingStaffRepository.findAll().stream()
                .map(mapperService::toCoachingStaffResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CoachingStaffResponse getStaffById(Long id) {
        return mapperService.toCoachingStaffResponse(findStaffEntity(id));
    }

    public CoachingStaffResponse updateStaff(Long id, CoachingStaffRequest request) {
        CoachingStaff staff = findStaffEntity(id);
        applyRequest(staff, request);
        return mapperService.toCoachingStaffResponse(coachingStaffRepository.save(staff));
    }

    public void deleteStaff(Long id) {
        CoachingStaff staff = findStaffEntity(id);
        coachingStaffRepository.delete(staff);
    }

    private CoachingStaff findStaffEntity(Long id) {
        return coachingStaffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Coaching staff not found with id: " + id));
    }

    private void applyRequest(CoachingStaff staff, CoachingStaffRequest request) {
        CricketTeam team = cricketTeamService.findTeamEntity(request.teamId());
        staff.setCoachName(request.coachName());
        staff.setRole(request.role());
        staff.setExperience(request.experience());
        staff.setTrophiesAsCoach(request.trophiesAsCoach());
        staff.setTeam(team);
    }
}
