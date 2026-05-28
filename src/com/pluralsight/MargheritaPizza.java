package com.pluralsight;

import java.util.ArrayList;

public class MargheritaPizza extends Pizza{

    public MargheritaPizza() {
        this.size = "MEDIUM 12\"";
        this.crust = "REGULAR";
        this.stuffedCrust = false;
        this.toppings = new ArrayList<>();
        this.toppings.add(new Topping("Mozzarella", "cheese"));
        this.toppings.add(new Topping("Tomatoes", "regular"));
        this.toppings.add(new Topping("Basil", "regular"));
        this.toppings.add(new Topping("Marinara", "regular"));
        this.toppings.add(new Topping("Olive Oil", "regular"));
    }
}

