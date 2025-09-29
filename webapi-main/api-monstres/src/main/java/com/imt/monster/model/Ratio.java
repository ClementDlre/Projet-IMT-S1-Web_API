package com.imt.monster.model;

import com.imt.monster.dto.RatioDto;

public class Ratio {
    private String stat;
    private double percent;

    public Ratio(String stat, double percent) {
        this.stat = stat;
        this.percent = percent;
    }

    public String getStat() {
        return stat;
    }

    public void setStat(String stat) {
        this.stat = stat;
    }

    public double getPercent() {
        return percent;
    }

    public void setPercent(double percent) {
        this.percent = percent;
    }
}
