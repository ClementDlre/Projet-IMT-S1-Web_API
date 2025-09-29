package com.imt.monster.model;

import java.util.List;
import java.util.UUID;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Document
@NoArgsConstructor
@AllArgsConstructor
public class Monster {
    @MongoId
    private UUID id;
    private String element;
    private UUID playerId;
    private String name;
    private int hp;
    private int atk;
    private int def;
    private int vit;
    private List<Skill> skills;
    private String image;
    private int level;
    private int xp;
    private int availableSkillPoints;

    public Monster(UUID playerId, String name, String element, int hp, int atk, int def, int vit, List<Skill> skills, String image, int xp, int level, int availableSkillPoints) {
        this.id = UUID.randomUUID();
        this.playerId = playerId;
        this.name = name;
        this.element = element;
        this.hp = hp;
        this.atk = atk;
        this.def = def;
        this.vit = vit;
        this.skills = skills;
        this.image = image;
        this.xp = xp;
        this.level = level;
        this.availableSkillPoints = availableSkillPoints;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getElement() {
        return element;
    }

    public void setElement(String element) {
        this.element = element;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getAtk() {
        return atk;
    }

    public void setAtk(int atk) {
        this.atk = atk;
    }

    public int getDef() {
        return def;
    }

    public void setDef(int def) {
        this.def = def;
    }

    public int getVit() {
        return vit;
    }

    public void setVit(int vit) {
        this.vit = vit;
    }

    public List<Skill> getSkills() {
        return skills;
    }

    public void setSkills(List<Skill> skills) {
        this.skills = skills;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public void setPlayerId(UUID playerId) {
        this.playerId = playerId;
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

    public void setAvailableSkillPoints(int i) {
        this.availableSkillPoints = i;
    }
}
