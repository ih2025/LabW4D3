package com.ironhack.bars;

public class Partido {
    private String name;
    private int percentage;

    public Partido(String name) {
        this.name = name;
        this.percentage = 0;
    }

    public String getName() {
        return name;
    }

    public int getPercentage() {
        return percentage;
    }

    public void setPercentage(int percentage) {
        this.percentage = percentage;
    }
}
