package com.imt.monster.dto;

import com.imt.monster.model.Ratio;
import com.imt.monster.model.Skill;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class SkillDto {
    @Max(3)
    @NotNull
    private int num;
    @NotNull
    @Min(0)
    private int dmg;
    @Valid
    @NotNull
    private RatioDto ratio;
    @Min(0)
    private int cooldown;
    @Min(1)
    private int currentLvl;
    @Min(1)
    @Max(10)
    private int lvlMax;

    public SkillDto(int num, int dmg, RatioDto ratio, int cooldown, int currentLvl, int lvlMax) {
        this.num = num;
        this.dmg = dmg;
        this.ratio = ratio;
        this.cooldown = cooldown;
        this.currentLvl = currentLvl;
        this.lvlMax = lvlMax;
    }

    public int getDmg() {
        return dmg;
    }

    public void setDmg(int dmg) {
        this.dmg = dmg;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public RatioDto getRatio() {
        return ratio;
    }

    public void setRatio(RatioDto ratio) {
        this.ratio = ratio;
    }

    public int getCooldown() {
        return cooldown;
    }

    public void setCooldown(int cooldown) {
        this.cooldown = cooldown;
    }

    public int getCurrentLvl() {
        return currentLvl;
    }

    public void setCurrentLvl(int currentLvl) {
        this.currentLvl = currentLvl;
    }

    public int getLvlMax() {
        return lvlMax;
    }

    public void setLvlMax(int lvlMax) {
        this.lvlMax = lvlMax;
    }

    public static SkillDto from(Skill skill) {
        return new SkillDto(skill.getNum(), skill.getDmg(), RatioDto.from(skill.getRatio()), skill.getCooldown(), skill.getCurrentLvl(), skill.getLvlMax());
    }

    public static Skill toSkill(SkillDto skillDto) {
        return new Skill(skillDto.getNum(), skillDto.getDmg(), RatioDto.toRatio(skillDto.getRatio()), skillDto.getCooldown(), skillDto.getCurrentLvl(), skillDto.getLvlMax());
    }

    @Override
    public String toString() {
        return "SkillDto{" +
                "num=" + num +
                ", dmg=" + dmg +
                ", ratio=" + ratio +
                ", cooldown=" + cooldown +
                ", currentLvl=" + currentLvl +
                ", lvlMax=" + lvlMax +
                '}';
    }
}
