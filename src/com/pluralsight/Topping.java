package com.pluralsight;

public class Topping extends Item {
    private String name;
    private String type;
    private boolean isExtra;

    public Topping(String name, String type) {
        this.name = name;
        this.type = type;
        this.isExtra = false;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public boolean isExtra() {
        return isExtra;
    }

    public void setExtra(boolean extra) {
        isExtra = extra;
    }

    public double getExtraPrice(int sizeIndex) {
        if (!isExtra) return 0;

        double[] meatExtraRates   = {0.50, 1.00, 1.50};
        double[] cheeseExtraRates = {0.30, 0.60, 0.90};

        switch (type) {
            case "meat"   -> { return meatExtraRates[sizeIndex]; }
            case "cheese" -> { return cheeseExtraRates[sizeIndex]; }
            default       -> { return 0; }
        }
    }

    @Override
    public double getPrice() {
        return 0;
    }

    @Override
    public String getDisplayInfo() {
        if (isExtra) {
            return name + " (extra)";
        }
        return name;
    }

    @Override
    public String toString() {
        return getDisplayInfo();
    }
}


















