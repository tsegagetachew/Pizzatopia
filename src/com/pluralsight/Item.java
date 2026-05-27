package com.pluralsight;

public abstract class Item implements Sellable {

    public abstract double getPrice();
    public abstract String getDisplayInfo();

    @Override
    public String toString() {
        return getDisplayInfo();
    }
}


