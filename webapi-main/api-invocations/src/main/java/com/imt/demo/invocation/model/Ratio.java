package com.imt.demo.invocation.model;

public class Ratio {
    private String stat;
    private double percent;

    public Ratio(){}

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
