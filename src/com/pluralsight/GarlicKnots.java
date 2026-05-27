package com.pluralsight;

public class GarlicKnots extends Item {

    private static final double PRICE = 1.50;

    @Override
    public double getPrice() {
        return PRICE;
    }

    @Override
    public String getDisplayInfo() {
        return toString();
    }

    @Override
    public String toString() {
        return "Garlic Knots\n\t" +
                String.format("Price: $%.2f", PRICE);
    }
}

