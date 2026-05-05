package com.examly.springapp.service;

import com.examly.springapp.entity.Team;
import java.util.List;

public interface TeamService {
    Team addTeam(Team team);
    Team updateTeam(Long teamId, Team team);
    List<Team> getAllTeams();
    Team getTeamById(Long teamId);
    boolean deleteTeam(Long teamId);
}
