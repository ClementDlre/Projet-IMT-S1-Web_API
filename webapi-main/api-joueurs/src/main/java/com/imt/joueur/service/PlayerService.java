package com.imt.joueur.service;

import com.imt.joueur.dao.PlayerDao;
import com.imt.joueur.exception.NotFoundException;
import com.imt.joueur.model.Player;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class PlayerService {
    private final PlayerDao playerDao;

    public PlayerService(PlayerDao playerDao) {
        this.playerDao = playerDao;
    }

    public Player getPlayerByUUID(UUID id){
        Optional<Player> player = playerDao.findById(id);

        if (!player.isPresent()) {
            return null;
        } else {
            return player.get();
        }
    }

    public double getPlayerLevelByUUID(UUID id){
        return getPlayerByUUID(id).getLevel();
    }

    public Player createPlayer(Player player){
        return playerDao.save(player);
    }

    public Player updatePlayerXp(UUID id, double xp) {
        Optional<Player> optionalPlayer = playerDao.findById(id);
        Player player = optionalPlayer.get();
        player.setXp(player.getXp()+xp);
        while (player.canLevelUp()){
            player.levelUp();
        }
        return playerDao.save(player);
    }


    public void deletePlayerMonster(UUID id, UUID monster) {
        Optional<Player> optionalPlayer = playerDao.findById(id);
        Player player = optionalPlayer.get();
        player.deleteMonster(monster);
        playerDao.save(player);
    }

    public Player getPlayerByName(String name) {
        return playerDao.findByName(name);
    }

}
