package com.imt.joueur.model;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Setter
@Document
public class Player {

    @MongoId
    private UUID id;
    private String name;
    private int level;
    private double xp;
    private List<UUID> monsters;

    private static final int BASE_XP = 50;
    private static final int MAX_LEVEL = 50;

    public Player(UUID id, String name, int level, double xp, List<UUID> monsters) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.xp = xp;
        this.monsters = monsters;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public int getLevel() {
        return level;
    }

    public double getXp() {
        return xp;
    }

    public List<UUID> getMonsters() {
        return monsters;
    }

    public void deleteMonster(UUID id){
        for(int i=0;i<monsters.size();i++){
            if(id== monsters.get(i)){
                monsters.remove(i);
            }
        }
    }

    public void addMonster(UUID id){
        if (monsters.size() > 10 + level) {
            throw new IllegalStateException("You can't have more than " + (10 + level) + " monsters");
        }

        monsters.add(id);
    }

    public void setLevel(int level) {
        if (level < 0) {
            throw new IllegalStateException("You can't have a level lower than 1");
        }

        if (level < this.level) {
            throw new IllegalStateException("You can't have a level lower than your current level");
        }

        if (level > MAX_LEVEL) {
            throw new IllegalStateException("You can't have a level higher than " + MAX_LEVEL);
        }

        this.level = level;
    }

    public void setXp(double xp) {
        this.xp = xp;
    }

    public void setMonsters(List<UUID> monsters) {
        this.monsters = monsters;
    }

    public boolean canLevelUp() {
        return xp >= calculateXp(level+1);
    }

    public void levelUp() {
        if (!canLevelUp()) {
            throw new IllegalStateException("You can't level up if you don't have enough xp");
        }

        level++;
        xp = 0;
    }

    public static double calculateXp(int level) {
        return BASE_XP * Math.pow(1.1, level - 1);
    }
}
