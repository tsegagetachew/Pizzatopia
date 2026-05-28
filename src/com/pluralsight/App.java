package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public class App {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Welcome to Pizzatopia!!!");
        homeScreen();
    }

    public static void homeScreen() {
        while (true) {
            formatSpaces();
            System.out.println("Welcome to Pizzatopia!");
            System.out.println("Select from the following options: ");
            System.out.println("\t1) New Order");
            System.out.println("\t0) Exit");
            System.out.print("Enter your selection: ");
            int userOption = scanner.nextInt();
            scanner.nextLine();

            formatSpaces();

            switch (userOption) {
                case 1 -> orderScreen();
                case 0 -> {
                    System.out.println("\nThank you for visiting Pizzatopia. Goodbye!");
                    scanner.close();
                    System.exit(0);
                }
                default -> waitAndContinue("Incorrect Option Entered ");
            }
        }
    }

    public static void orderScreen() {
        Order order = new Order();

        boolean run = true;
        while (run) {
            formatSpaces();
            System.out.println("Order Screen");
            System.out.println("Select from the following options: ");

            if (!order.isEmpty()) {
                order.displayOrderDetails();
                System.out.println();
            }

            System.out.println("\t1) Add Pizza");
            System.out.println("\t2) Add Signature Pizza");
            System.out.println("\t3) Add Drink");
            System.out.println("\t4) Add Garlic Knots");
            System.out.println("\t5) Checkout");
            System.out.println("\t0) Cancel Order");
            System.out.print("Enter your selection: ");
            int userOption = scanner.nextInt();
            scanner.nextLine();

            formatSpaces();

            switch (userOption) {
                case 1 -> addPizzaScreen(order);
                case 2 -> addSignaturePizSzaScreen(order);
                case 3 -> addDrinkScreen(order);
                case 4 -> {
                    order.addItem(new GarlicKnots());
                    System.out.println("Garlic Knots added!");
                    waitAndContinue("");
                }
                case 5 -> {
                    if (order.isEmpty()) {
                        waitAndContinue("Your order is empty! Add something first. ");
                    } else {
                        checkoutScreen(order);
                        run = false;
                    }
                }
                case 0 -> {
                    System.out.println("Order cancelled. Returning to home screen.");
                    run = false;
                }
                default -> waitAndContinue("Incorrect Option Entered ");
            }
        }
    }

    public static void addPizzaScreen(Order order) {
        Pizza pizza = new Pizza();
        ArrayList<Topping> toppings = new ArrayList<>();

        formatSpaces();
        System.out.println("Pizza Size: ");
        System.out.println("\t1) Personal 8\"  - $8.50");
        System.out.println("\t2) Medium 12\"   - $12.00");
        System.out.println("\t3) Large 16\"    - $16.50");
        System.out.print("Enter your selection: ");
        int sizeChoice = scanner.nextInt();
        scanner.nextLine();

        switch (sizeChoice) {
            case 1 -> pizza.setSize("Personal 8\"");
            case 2 -> pizza.setSize("Medium 12\"");
            case 3 -> pizza.setSize("Large 16\"");
            default -> {
                waitAndContinue("Invalid size. Returning to order screen. ");
                return;
            }
        }

        formatSpaces();
        System.out.println("Crust Type: ");
        System.out.println("\t1) Thin");
        System.out.println("\t2) Regular");
        System.out.println("\t3) Thick");
        System.out.println("\t4) Cauliflower");
        System.out.print("Enter your selection: ");
        int crustChoice = scanner.nextInt();
        scanner.nextLine();

        switch (crustChoice) {
            case 1 -> pizza.setCrust("Thin");
            case 2 -> pizza.setCrust("Regular");
            case 3 -> pizza.setCrust("Thick");
            case 4 -> pizza.setCrust("Cauliflower");
            default -> {
                waitAndContinue("Invalid crust. Returning to order screen. ");
                return;
            }
        }

        formatSpaces();
        String[] meats = {"Pepperoni", "Sausage", "Ham", "Bacon", "Chicken", "Meatball"};
        System.out.println("Meat Toppings (premium): ");
        int temp = 1;
        for (String meat : meats) {
            System.out.println("\t" + temp + ") " + meat);
            temp++;
        }
        System.out.println("\t0) Done");
        int meatChoice = -1;
        while (meatChoice != 0) {
            System.out.print("Enter your selection (0 when done): ");
            meatChoice = scanner.nextInt();
            scanner.nextLine();
            if (meatChoice >= 1 && meatChoice <= meats.length) {
                Topping meatTopping = new Topping(meats[meatChoice - 1], "meat");
                System.out.print("Would you like extra " + meats[meatChoice - 1] + "? (y/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                    meatTopping.setExtra(true);
                }
                toppings.add(meatTopping);
                System.out.println(meats[meatChoice - 1] + " added!");
            }
        }

        //CHEESE TOPPINGS
        formatSpaces();
        String[] cheeses = {"Mozzarella", "Parmesan", "Ricotta", "Goat Cheese", "Buffalo"};
        System.out.println("Cheese Toppings (premium): ");
        temp = 1;
        for (String cheese : cheeses) {
            System.out.println("\t" + temp + ") " + cheese);
            temp++;
        }
        System.out.println("\t0) Done");
        int cheeseChoice = -1;
        while (cheeseChoice != 0) {
            System.out.print("Enter your selection (0 when done): ");
            cheeseChoice = scanner.nextInt();
            scanner.nextLine();
            if (cheeseChoice >= 1 && cheeseChoice <= cheeses.length) {
                Topping cheeseTopping = new Topping(cheeses[cheeseChoice - 1], "cheese");
                System.out.print("Would you like extra " + cheeses[cheeseChoice - 1] + "? (y/n): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                    cheeseTopping.setExtra(true);
                }
                toppings.add(cheeseTopping);
                System.out.println(cheeses[cheeseChoice - 1] + " added!");
            }
        }

        // Toppings
        formatSpaces();
        String[] regulars = {"Onions", "Mushrooms", "Bell Peppers", "Olives", "Tomatoes", "Spinach", "Basil", "Pineapple", "Anchovies"};
        System.out.println("Regular Toppings (free): ");
        temp = 1;
        for (String regular : regulars) {
            System.out.println("\t" + temp + ") " + regular);
            temp++;
        }
        System.out.println("\t0) Done");
        int regularChoice = -1;
        while (regularChoice != 0) {
            System.out.print("Enter your selection (0 when done): ");
            regularChoice = scanner.nextInt();
            scanner.nextLine();
            if (regularChoice >= 1 && regularChoice <= regulars.length) {
                toppings.add(new Topping(regulars[regularChoice - 1], "regular"));
                System.out.println(regulars[regularChoice - 1] + " added!");
            }
        }

        //Sauces
        formatSpaces();
        String[] sauces = {"Marinara", "Alfredo", "Pesto", "BBQ", "Buffalo Sauce", "Olive Oil"};
        System.out.println("Sauces (free): ");
        temp = 1;
        for (String sauce : sauces) {
            System.out.println("\t" + temp + ") " + sauce);
            temp++;
        }
        System.out.println("\t0) Done");
        int sauceChoice = -1;
        while (sauceChoice != 0) {
            System.out.print("Enter your selection (0 when done): ");
            sauceChoice = scanner.nextInt();
            scanner.nextLine();
            if (sauceChoice >= 1 && sauceChoice <= sauces.length) {
                toppings.add(new Topping(sauces[sauceChoice - 1], "regular"));
                System.out.println(sauces[sauceChoice - 1] + " added!");
            }
        }

        // Stuffed crust
        formatSpaces();
        System.out.print("Would you like stuffed crust? (y/n): ");
        pizza.setStuffedCrust(scanner.nextLine().trim().equalsIgnoreCase("y"));

        // final
        pizza.setToppings(toppings);
        order.addItem(pizza);
        System.out.println("\nPizza added to your order!");
        waitAndContinue("");
    }

    public static void addSignaturePizSzaScreen(Order order) {
        formatSpaces();
        System.out.println("\t1) Margherita  - Thin crust, Mozzarella, Tomatoes, Basil, Marinara");
        System.out.println("\t2) Veggie      - Regular crust, Mozzarella, Bell Peppers, Onions,");
        System.out.println("\t                 Mushrooms, Olives, Spinach, Pesto");
        System.out.println("\t0) Back");
        System.out.print("Enter your selection: ");
        int pizzaChoice = scanner.nextInt();
        scanner.nextLine();

        if (pizzaChoice == 0) return; // User picked Back — go back to orderScreen()

        formatSpaces();
        System.out.println("Pizza Size: ");
        System.out.println("\t1) Personal 8\"  - $8.50");
        System.out.println("\t2) Medium 12\"   - $12.00");
        System.out.println("\t3) Large 16\"    - $16.50");
        System.out.print("Enter your selection: ");
        int sizeChoice = scanner.nextInt();
        scanner.nextLine();

        String size;
        switch (sizeChoice) {
            case 1 -> size = "Personal 8\"";
            case 2 -> size = "Medium 12\"";
            case 3 -> size = "Large 16\"";
            default -> {
                waitAndContinue("Invalid size. Returning to order screen. ");
                return;
            }
        }

        switch (pizzaChoice) {
            case 1 -> {
                order.addItem(createMargherita(size));
                System.out.println("\nMargherita Pizza added to your order!");
            }
            case 2 -> {
                order.addItem(createVeggie(size));
                System.out.println("\nVeggie Pizza added to your order!");
            }
            default -> {
                waitAndContinue("Invalid selection. Returning to order screen. ");
                return;
            }
        }

        waitAndContinue("");
    }
    public static Pizza createMargherita(String size) {
        ArrayList<Topping> toppings = new ArrayList<>();

        toppings.add(new Topping("Mozzarella", "cheese"));
        toppings.add(new Topping("Tomatoes",   "regular"));
        toppings.add(new Topping("Basil",      "regular"));
        toppings.add(new Topping("Marinara",   "regular"));

        return new Pizza(size, "Thin", toppings, false);
    }


    public static Pizza createVeggie(String size) {
        // This entire method is NEW — builds a pre-set Veggie pizza
        ArrayList<Topping> toppings = new ArrayList<>();

        toppings.add(new Topping("Mozzarella",   "cheese"));
        toppings.add(new Topping("Bell Peppers", "regular"));
        toppings.add(new Topping("Onions",       "regular"));
        toppings.add(new Topping("Mushrooms",    "regular"));
        toppings.add(new Topping("Olives",       "regular"));
        toppings.add(new Topping("Spinach",      "regular"));
        toppings.add(new Topping("Pesto",        "regular"));

        return new Pizza( size, "Regular", toppings, false);
    }


    public static void addDrinkScreen(Order order) {
        formatSpaces();
        System.out.println("Drink Size: ");
        System.out.println("\t1) Small  - $2.00");
        System.out.println("\t2) Medium - $2.50");
        System.out.println("\t3) Large  - $3.00");
        System.out.print("Enter your selection: ");
        int sizeChoice = scanner.nextInt();
        scanner.nextLine();

        String drinkSize;
        switch (sizeChoice) {
            case 1 -> drinkSize = "SMALL";
            case 2 -> drinkSize = "MEDIUM";
            case 3 -> drinkSize = "LARGE";
            default -> {
                waitAndContinue("Invalid size. Returning to order screen. ");
                return;
            }
        }

        formatSpaces();
        String[] flavors = {"Coke", "Diet Coke", "Sprite", "Orange", "Lemonade", "Water"};
        System.out.println("Drink Flavor: ");
        int temp = 1;
        for (String flavor : flavors) {
            System.out.println("\t" + temp + ") " + flavor);
            temp++;
        }
        System.out.print("Enter your selection: ");
        int flavorChoice = scanner.nextInt();
        scanner.nextLine();

        if (flavorChoice >= 1 && flavorChoice <= flavors.length) {
            System.out.print("Would you like ice? (y/n): ");
            boolean hasIce = scanner.nextLine().trim().equalsIgnoreCase("y");
            order.addItem(new Drink(drinkSize, flavors[flavorChoice - 1], hasIce));
            System.out.println("\nDrink added to your order!");
            waitAndContinue("");
        } else {
            waitAndContinue("Invalid choice. Returning to order screen. ");
        }
    }

    public static void checkoutScreen(Order order) {
        formatSpaces();
        System.out.println("Checkout");
        order.displayOrderDetails();

        System.out.println("\t1) Confirm Order");
        System.out.println("\t0) Cancel Order");
        System.out.print("Enter your selection: ");
        int userOption = scanner.nextInt();
        scanner.nextLine();

        switch (userOption) {
            case 1 -> {
                order.saveReceipt();
                System.out.println("Thank you! Your order has been placed.");
                waitAndContinue("");
            }
            case 0 -> {
                System.out.println("Order cancelled. Returning to home screen.");
                waitAndContinue("");
            }
            default -> waitAndContinue("Incorrect Option Entered ");
        }
    }

    public static void waitAndContinue(String message) {
        System.out.println(message + "(press ENTER to continue)");
        scanner.nextLine();
        formatSpaces();
    }

    public static void formatSpaces() {
        System.out.println("\n\n\n\n");
    }

}




