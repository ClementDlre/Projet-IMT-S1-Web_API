package com.imt.monster.dto;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.imt.monster.model.Monster;
import com.imt.monster.model.Skill;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@NoArgsConstructor
public class MonsterDto {
    private UUID id;
    private UUID playerId;
    private String name;
    private String element;
    private Integer hp;
    private Integer atk;
    private Integer def;
    private Integer vit;
    private List<SkillDto> skills = new ArrayList<>();
    private String image;
    private int level;
    private int xp;
    private int availableSkillPoints;

    public MonsterDto(UUID id, UUID PlayerId, String name, String element, Integer hp, Integer atk, Integer def, Integer vit, List<SkillDto> skills, String image, int level, int xp, int availableSkillPoints) {
        this.id = id;
        this.playerId = PlayerId;
        this.name = name;
        this.element = element;
        this.hp = hp;
        this.atk = atk;
        this.def = def;
        this.vit = vit;
        this.skills = skills;
        this.image = image;
        this.level = level;
        this.xp = xp;
        this.availableSkillPoints = availableSkillPoints;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public UUID getId() {
        return id;
    }

    public @NotNull String getElement() {
        return element;
    }

    public @NotNull @Min(1) Integer getAtk() {
        return atk;
    }

    public @NotNull @Min(1) Integer getHp() {
        return hp;
    }

    public @NotNull @Min(1) Integer getDef() {
        return def;
    }

    public @NotNull @Min(1) Integer getVit() {
        return vit;
    }

    public List<SkillDto> getSkills() {
        return skills;
    }

    public static MonsterDto from(Monster monster) {
        return new MonsterDto(
                monster.getId(),
                monster.getPlayerId(),
                monster.getName(),
                monster.getElement(),
                monster.getHp(),
                monster.getAtk(),
                monster.getDef(),
                monster.getVit(),
                monster.getSkills().stream().map(SkillDto::from).toList(),
                monster.getImage(),
                monster.getLevel(),
                monster.getXp(),
                monster.getAvailableSkillPoints()
                );
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getLevel() {
        return level;
    }

    public int getXp() {
        return xp;
    }

    public int getAvailableSkillPoints() {
        return availableSkillPoints;
    }

    @Override
    public String toString() {
        return "MonsterDto{" +
                "id=" + id +
                ", playerId=" + playerId +
                ", name='" + name + '\'' +
                ", element='" + element + '\'' +
                ", hp=" + hp +
                ", atk=" + atk +
                ", def=" + def +
                ", vit=" + vit +
                ", skills=" + skills +
                ", image='" + image +
                ", level=" + level +
                ", xp=" + xp +
                ", availableSkillPoints=" + availableSkillPoints +
                '}';
    }
}
