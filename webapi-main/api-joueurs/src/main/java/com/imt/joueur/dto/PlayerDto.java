package com.imt.joueur.dto;

import com.imt.joueur.model.Player;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Setter
@NoArgsConstructor
public class PlayerDto {
    @NotNull
    private UUID id;

    @NotNull
    @NotBlank
    private String name;

    private int level;
    private double xp;
    private List<UUID> monsters;

    public PlayerDto(UUID id, String name, int level, double xp, List<UUID> monsters) {
        this.name = name;
        this.id = id;
        this.level = level;
        this.xp = xp;
        this.monsters = monsters;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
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

    public static PlayerDto from(Player player) {
        return new PlayerDto(player.getId(), player.getName(), player.getLevel(), player.getXp(), player.getMonsters());
    }
}
