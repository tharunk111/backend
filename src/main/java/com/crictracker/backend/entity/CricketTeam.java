package com.crictracker.backend.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cricket_teams")
public class CricketTeam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String teamName;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CricketPlayer> players = new ArrayList<>();

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CoachingStaff> coachingStaff = new ArrayList<>();

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<SupportStaff> supportStaff = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public List<CricketPlayer> getPlayers() {
        return players;
    }

    public void setPlayers(List<CricketPlayer> players) {
        this.players = players;
    }

    public List<CoachingStaff> getCoachingStaff() {
        return coachingStaff;
    }

    public void setCoachingStaff(List<CoachingStaff> coachingStaff) {
        this.coachingStaff = coachingStaff;
    }

    public List<SupportStaff> getSupportStaff() {
        return supportStaff;
    }

    public void setSupportStaff(List<SupportStaff> supportStaff) {
        this.supportStaff = supportStaff;
    }
}
