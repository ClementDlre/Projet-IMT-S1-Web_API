package com.imt.demo.invocation.request;

import com.imt.demo.invocation.model.Skill;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Setter
@NoArgsConstructor
public class MonsterCreateRequest {
    @NotNull
    private UUID id;

    @NotNull
    private UUID playerId;

    @NotNull
    private String name;

    @NotNull
    private String element;

    @NotNull
    @Min(1)
    private Integer hp;

    @NotNull
    @Min(1)
    private Integer atk;

    @NotNull
    @Min(1)
    private Integer def;

    @NotNull
    @Min(1)
    private Integer vit;

    @Valid
    @NotNull
    @Size(min = 3, max = 3)
    private List<Skill> skills = new ArrayList<>();

    private double lootRate;

    @NotNull
    private String image;

    public MonsterCreateRequest(UUID id, UUID playerId, String name, String element, Integer hp, Integer atk, Integer def, Integer vit, List<Skill> skills, double lootRate, String image) {
        this.id = id;
        this.playerId = playerId;
        this.name = name;
        this.element = element;
        this.hp = hp;
        this.atk = atk;
        this.def = def;
        this.vit = vit;
        this.skills = skills;
        this.lootRate = lootRate;
        this.image = image;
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

    public List<Skill> getSkills() {
        return skills;
    }

    public double getLootRate() {
        return lootRate;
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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public String toString() {
        return "MonsterCreateRequest{" +
                "id=" + id +
                ", playerId=" + playerId +
                ", name='" + name + '\'' +
                ", element='" + element + '\'' +
                ", hp=" + hp +
                ", atk=" + atk +
                ", def=" + def +
                ", vit=" + vit +
                ", skills=" + skills +
                ", lootRate=" + lootRate +
                ", image='" + image + '\'' +
                '}';
    }
}
