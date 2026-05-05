package com.examly.springapp.controller;

import com.examly.springapp.entity.Player;
import com.examly.springapp.service.OrganizerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/organizer")
public class OrganizerController {

    @Autowired
    private OrganizerService organizerService;

    @PostMapping("/assign-player")
    public boolean assignPlayer(@RequestParam Long playerId, @RequestParam Long teamId) {
        return organizerService.assignPlayerToTeam(playerId, teamId);
    }

    @GetMapping("/unsold-players")
    public List<Player> getUnsoldPlayers() {
        return organizerService.getUnsoldPlayers();
    }

    @GetMapping("/sold-players")
    public List<Player> getSoldPlayers() {
        return organizerService.getSoldPlayers();
    }

    @PutMapping("/release-player/{playerId}")
    public boolean releasePlayer(@PathVariable Long playerId) {
        organizerService.releasePlayerFromTeam(playerId);
        return true;
    }

    @GetMapping("/player-list/{teamId}")
    public List<Player> getPlayerListByTeam(@PathVariable Long teamId) {
        return organizerService.getPlayerListByTeamId(teamId);
    }
}
