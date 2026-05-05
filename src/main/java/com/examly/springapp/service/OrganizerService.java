package com.examly.springapp.service;

import com.examly.springapp.entity.Player;
import java.util.List;

public interface OrganizerService {
    List<Player> getUnsoldPlayers();
    List<Player> getSoldPlayers();
    boolean assignPlayerToTeam(Long playerId, Long teamId);
    void releasePlayerFromTeam(Long playerId);
    List<Player> getPlayerListByTeamId(Long teamId);
}
