package com.imt.monster.model;

public class Skill {
    private int num;
    private int dmg;
    private Ratio ratio;
    private int cooldown;
    private int currentLvl;
    private int lvlMax;

    public Skill(int num, int dmg, Ratio ratio, int cooldown, int currentLvl, int lvlMax) {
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

    public Ratio getRatio() {
        return ratio;
    }

    public void setRatio(Ratio ratio) {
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
}
