package com.imt.joueur.builder;

import com.imt.joueur.model.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class PlayerBuilder {
    private UUID id;
    private String name;
    private int level;
    private double xp;
    private List<UUID> monsters = new ArrayList<>();

    public PlayerBuilder setId(UUID id) {
        this.id = id;
        return this;
    }

    public PlayerBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public PlayerBuilder setLevel(int level) {
        this.level = level;
        return this;
    }

    public PlayerBuilder setXp(double xp) {
        this.xp = xp;
        return this;
    }

    public PlayerBuilder setMonsters(List<UUID> monsters) {
        this.monsters = monsters;
        return this;
    }

    public PlayerBuilder addMonster(UUID monster) {
        this.monsters.add(monster);
        return this;
    }

    public PlayerBuilder removeMonster(UUID monster) {
        this.monsters.remove(monster);
        return this;
    }

    public Player build() {
        return new Player(id, name, level, xp, monsters);
    }
}
