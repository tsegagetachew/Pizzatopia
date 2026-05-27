package com.pluralsight;

import java.util.ArrayList;

public class Drink extends Item {

    protected String drinkSize;
    protected String drinkFlavor;
    protected boolean hasIce;

    static ArrayList<Drink> drinkFlavors = new ArrayList<>();

    public Drink(String drinkSize, String drinkFlavor, boolean hasIce) {
        this.drinkSize   = drinkSize.trim().toUpperCase();
        this.drinkFlavor = drinkFlavor.trim().toUpperCase();
        this.hasIce      = hasIce;
    }

    public Drink(String drinkFlavor) {
        this.drinkFlavor = drinkFlavor;
    }

    public String getDrinkSize() {
        return drinkSize;
    }

    public String getDrinkFlavor() {
        return drinkFlavor;
    }

    public boolean isHasIce() {
        return hasIce;
    }

    public static void toStringDrinkFlavors() {
        int temp = 1;
        System.out.println("\nList of Drink Flavors: ");
        for (Drink flavors : drinkFlavors) {
            System.out.println(temp + ".) " + flavors.getDrinkFlavor());
            temp++;
        }
    }

    @Override
    public double getPrice() {
        switch (drinkSize) {
            case "SMALL"  -> { return 2.00; }
            case "MEDIUM" -> { return 2.50; }
            case "LARGE"  -> { return 3.00; }
            default       -> { return 0.0;  }
        }
    }

    @Override
    public String getDisplayInfo() {
        return toString();
    }

    @Override
    public String toString() {
        if (hasIce) {
            return "Size: " + drinkSize + "\n\t" +
                    "Flavor: " + drinkFlavor + "\n\t" +
                    "Ice: Yes\n\t" +
                    String.format("Price: $%.2f", getPrice());
        } else {
            return "Size: " + drinkSize + "\n\t" +
                    "Flavor: " + drinkFlavor + "\n\t" +
                    "Ice: No\n\t" +
                    String.format("Price: $%.2f", getPrice());
        }
    }
}


