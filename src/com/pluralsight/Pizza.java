package com.pluralsight;

import java.util.ArrayList;

public class Pizza extends Item {

    protected String size;
    protected String crust;
    protected ArrayList<Topping> toppings;
    protected boolean stuffedCrust;

    private static final double[] BASE_PRICES   = {8.50, 12.00, 16.50};
    private static final double[] MEAT_PRICES   = {1.00,  2.00,  3.00};
    private static final double[] CHEESE_PRICES = {0.75,  1.50,  2.25};

    public Pizza(String size, String crust, ArrayList<Topping> toppings, boolean stuffedCrust) {
        this.size         = size.trim().toUpperCase();
        this.crust        = crust.trim().toUpperCase();
        this.toppings     = toppings;
        this.stuffedCrust = stuffedCrust;
    }

    public Pizza() {
        this.toppings = new ArrayList<>();
    }

    public void setSize(String size) {
        this.size = size.trim().toUpperCase();
    }

    public void setCrust(String crust) {
        this.crust = crust.trim().toUpperCase();
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public void setToppings(ArrayList<Topping> toppings) {
        this.toppings = toppings;
    }

    public String getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    public boolean isStuffedCrust() {
        return stuffedCrust;
    }

    public boolean hasAnyMeat() {
        if (toppings.isEmpty()) return false;
        for (Topping t : toppings) {
            if (t.getType().equals("meat")) return true;
        }
        return false;
    }

    public boolean hasAnyCheese() {
        if (toppings.isEmpty()) return false;
        for (Topping t : toppings) {
            if (t.getType().equals("cheese")) return true;
        }
        return false;
    }

    private int getSizeIndex() {
        if (size.contains("8"))  return 0;
        if (size.contains("12")) return 1;
        return 2;
    }

    @Override
    public double getPrice() {
        int idx = getSizeIndex();
        double total = BASE_PRICES[idx];

        for (Topping t : toppings) {
            switch (t.getType()) {
                case "meat":
                    total += MEAT_PRICES[idx];
                    total += t.getExtraPrice(idx);
                    break;
                case "cheese":
                    total += CHEESE_PRICES[idx];
                    total += t.getExtraPrice(idx);
                    break;
            }
        }

        return total;
    }


    @Override
    public String getDisplayInfo() {
        if (stuffedCrust) {
            if (toppings.isEmpty()) {
                return "Size: " + size + "\n\t" +
                        "Crust: " + crust + "\n\t" +
                        "Stuffed Crust: Yes\n\t" +
                        "Toppings: None\n\t" +
                        String.format("Price: $%.2f", getPrice());
            } else {
                return "Size: " + size + "\n\t" +
                        "Crust: " + crust + "\n\t" +
                        "Stuffed Crust: Yes\n\t" +
                        "Toppings: " + toppings + "\n\t" +
                        String.format("Price: $%.2f", getPrice());
            }
        } else {
            if (toppings.isEmpty()) {
                return "Size: " + size + "\n\t" +
                        "Crust: " + crust + "\n\t" +
                        "Stuffed Crust: No\n\t" +
                        "Toppings: None\n\t" +
                        String.format("Price: $%.2f", getPrice());
            } else {
                return "Size: " + size + "\n\t" +
                        "Crust: " + crust + "\n\t" +
                        "Stuffed Crust: No\n\t" +
                        "Toppings: " + toppings + "\n\t" +
                        String.format("Price: $%.2f", getPrice());
            }
        }
    }

    @Override
    public String toString() {
        return getDisplayInfo();
    }
}



