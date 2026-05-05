package com.examly.springapp.service.serviceImpl;

import com.examly.springapp.entity.Team;
import com.examly.springapp.repository.TeamRepo;
import com.examly.springapp.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TeamServiceImpl implements TeamService {

    @Autowired
    private TeamRepo teamRepo;

    @Override
    public Team addTeam(Team team) {
        return teamRepo.save(team);
    }

    @Override
    public Team updateTeam(Long teamId, Team team) {
        Team existing = teamRepo.findById(teamId).orElseThrow();
        existing.setName(team.getName());
        existing.setMaximumBudget(team.getMaximumBudget());
        return teamRepo.save(existing);
    }

    @Override
    public List<Team> getAllTeams() {
        return teamRepo.findAll();
    }

    @Override
    public Team getTeamById(Long teamId) {
        return teamRepo.findById(teamId).orElse(null);
    }

    @Override
    public boolean deleteTeam(Long teamId) {
        teamRepo.deleteById(teamId);
        return true;
    }
}
