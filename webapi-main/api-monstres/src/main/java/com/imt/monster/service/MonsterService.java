package com.imt.monster.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.imt.monster.exception.NotFoundException;
import org.springframework.stereotype.Service;

import com.imt.monster.dao.MonsterDao;
import com.imt.monster.model.Monster;

@Service
public class MonsterService {
    private final MonsterDao monsterDao;

    public MonsterService(MonsterDao monsterDao) {
        this.monsterDao = monsterDao;
    }

    public List<Monster> getMonsterList(List<UUID> playerListMonsterUUID) {
        List<Monster> listMonster = new ArrayList<>();
        for(UUID monsterId: playerListMonsterUUID) {
            Optional<Monster> monster = monsterDao.findById(monsterId);
            if (monster.isPresent()) {
                listMonster.add(monster.get());
            }
        }
        return listMonster;
    }

    public List<Monster> getMonsterListByPlayerId(UUID playerId) {
        return monsterDao.findByPlayerId(playerId);
    }

    public Monster getMonster(UUID monsterId) {
        Optional<Monster> monster = monsterDao.findById(monsterId);

        if (monster.isPresent()) {
            return monster.get();
        }

        throw new NotFoundException();
    }

    public Monster createMonster(Monster monster){
        return monsterDao.save(monster);
    }

    public List<Monster> getAllMonsters() {

        return monsterDao.findAll();
    }

    public List<Monster> getMonsterList(UUID playerId) {
        return monsterDao.findByPlayerId(playerId);
    }

    public void deleteMonster(UUID monsterId) {
        monsterDao.deleteById(monsterId);
    }

    public void saveMonster(Monster monster) {
        this.monsterDao.save(monster);
    }
}
