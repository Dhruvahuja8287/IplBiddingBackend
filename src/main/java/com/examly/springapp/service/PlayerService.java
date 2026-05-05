package com.examly.springapp.service;

import com.examly.springapp.entity.Player;
import java.util.List;

public interface PlayerService {
    Player addPlayer(Player player);
    Player updatePlayer(Long playerId, Player player);
    List<Player> getAllPlayers();
    Player getPlayerById(Long playerId);
    boolean deletePlayer(Long playerId);
}
