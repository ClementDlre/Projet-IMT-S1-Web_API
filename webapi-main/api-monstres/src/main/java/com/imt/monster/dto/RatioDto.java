package com.imt.monster.dto;

import com.imt.monster.model.Ratio;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class RatioDto {
    @NotNull
    @NotBlank
    private String stat;
    @Min(0)
    private double percent;

    public RatioDto(String name, double ratio) {
        this.stat = name;
        this.percent = ratio;
    }

    public static Ratio toRatio(RatioDto ratio) {
        return new Ratio(ratio.getStat(), ratio.getPercent());
    }

    public String getStat() {
        return stat;
    }

    public double getPercent() {
        return percent;
    }

    public static RatioDto from(Ratio ratio) {
        return new RatioDto(ratio.getStat(), ratio.getPercent());
    }

    @Override
    public String toString() {
        return "RatioDto{" +
                "stat='" + stat + '\'' +
                ", percent=" + percent +
                '}';
    }
}
