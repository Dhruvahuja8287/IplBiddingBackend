package com.examly.springapp.service.serviceImpl;

import com.examly.springapp.entity.Player;
import com.examly.springapp.repository.PlayerRepo;
import com.examly.springapp.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlayerServiceImpl implements PlayerService {

    @Autowired
    private PlayerRepo playerRepo;

    @Override
    public Player addPlayer(Player player) {
        return playerRepo.save(player);
    }

    @Override
    public Player updatePlayer(Long playerId, Player player) {
        Player existing = playerRepo.findById(playerId).orElseThrow();
        existing.setName(player.getName());
        existing.setAge(player.getAge());
        existing.setCategory(player.getCategory());
        existing.setBiddingPrice(player.getBiddingPrice());
        existing.setSold(player.isSold());
        return playerRepo.save(existing);
    }

    @Override
    public List<Player> getAllPlayers() {
        return playerRepo.findAll();
    }

    @Override
    public Player getPlayerById(Long playerId) {
        return playerRepo.findById(playerId).orElse(null);
    }

    @Override
    public boolean deletePlayer(Long playerId) {
        playerRepo.deleteById(playerId);
        return true;
    }
}
