package com.pluralsight;

import java.util.ArrayList;

public class VeggiePizza extends Pizza {
    public VeggiePizza() {
        this.size = "PERSONAL 8\"";
        this.crust = "REGULAR";
        this.stuffedCrust = false;
        this.toppings = new ArrayList<>();
        this.toppings.add(new Topping("Bell Peppers", "regular"));
        this.toppings.add(new Topping("Spinach", "regular"));
        this.toppings.add(new Topping("Olives", "regular"));
        this.toppings.add(new Topping("Onions", "regular"));
        this.toppings.add(new Topping("Marinara", "regular"));
        this.toppings.add(new Topping("Mozzarella", "cheese"));
    }
}

