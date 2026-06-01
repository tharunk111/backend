package com.crictracker.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "coaching_staff")
public class CoachingStaff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String coachName;

    @Column(nullable = false, length = 80)
    private String role;

    @Column(nullable = false)
    private Integer experience;

    @Column(nullable = false)
    private Integer trophiesAsCoach;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    private CricketTeam team;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCoachName() {
        return coachName;
    }

    public void setCoachName(String coachName) {
        this.coachName = coachName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public Integer getTrophiesAsCoach() {
        return trophiesAsCoach;
    }

    public void setTrophiesAsCoach(Integer trophiesAsCoach) {
        this.trophiesAsCoach = trophiesAsCoach;
    }

    public CricketTeam getTeam() {
        return team;
    }

    public void setTeam(CricketTeam team) {
        this.team = team;
    }
}
