package com.examly.springapp.service.serviceImpl;

import com.examly.springapp.entity.Player;
import com.examly.springapp.entity.Team;
import com.examly.springapp.exception.ExceedsTeamBudgetException;
import com.examly.springapp.exception.PlayerAlreadyAssignedException;
import com.examly.springapp.repository.PlayerRepo;
import com.examly.springapp.repository.TeamRepo;
import com.examly.springapp.service.OrganizerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrganizerServiceImpl implements OrganizerService {

    @Autowired
    private PlayerRepo playerRepo;

    @Autowired
    private TeamRepo teamRepo;

    @Override
    public List<Player> getUnsoldPlayers() {
        return playerRepo.findBySold(false);
    }

    @Override
    public List<Player> getSoldPlayers() {
        return playerRepo.findBySold(true);
    }

    @Override
    public boolean assignPlayerToTeam(Long playerId, Long teamId) {
        Player player = playerRepo.findById(playerId).orElseThrow();
        if (player.isSold()) throw new PlayerAlreadyAssignedException("Player already assigned");

        Team team = teamRepo.findById(teamId).orElseThrow();
        double currentSpend = playerRepo.findByTeamId(teamId)
                .stream().mapToDouble(Player::getBiddingPrice).sum();

        if (currentSpend + player.getBiddingPrice() > team.getMaximumBudget()) {
            throw new ExceedsTeamBudgetException("Exceeds team budget");
        }

        player.setTeam(team);
        player.setSold(true);
        playerRepo.save(player);
        return true;
    }

    @Override
    public void releasePlayerFromTeam(Long playerId) {
        Player player = playerRepo.findById(playerId).orElseThrow();
        player.setTeam(null);
        player.setSold(false);
        playerRepo.save(player);
    }

    @Override
    public List<Player> getPlayerListByTeamId(Long teamId) {
        return playerRepo.findByTeamId(teamId);
    }
}
