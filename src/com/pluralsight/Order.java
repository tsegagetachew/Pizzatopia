package com.pluralsight;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Order {

    private ArrayList<Item> cart;
    private LocalDateTime orderTime;

    public Order() {
        this.cart      = new ArrayList<>();
        this.orderTime = LocalDateTime.now();
    }

    public void addItem(Item item) {
        cart.add(item);
    }

    public ArrayList<Item> getCart() { return cart; }

    public boolean isEmpty() {
        return cart.stream()
                .findAny()
                .isEmpty();
    }

    public boolean hasPizza() {
        return cart.stream()
                .anyMatch(item -> item instanceof Pizza);
    }



    public double getTotal() {
        return cart.stream()
                .mapToDouble(Item::getPrice)
                .reduce(0, Double::sum);
    }

    public void displayOrderDetails() {
        int[] pizzaTemp  = {1};
        int[] drinkTemp  = {1};
        int[] knotsTemp  = {1};

        System.out.println("\nYour Order: ");

        cart.stream()
                .sorted((a, b) -> cart.indexOf(b) - cart.indexOf(a))
                .forEach(item -> {
                    if (item instanceof Pizza) {
                        System.out.println("\nPizza " + pizzaTemp[0] + ".) \n\t" + item);
                        pizzaTemp[0]++;
                    } else if (item instanceof Drink) {
                        System.out.println("\nDrink " + drinkTemp[0] + ".) \n\t" + item);
                        drinkTemp[0]++;
                    } else if (item instanceof GarlicKnots) {
                        System.out.println("\nGarlic Knots " + knotsTemp[0] + ".) \n\t" + item);
                        knotsTemp[0]++;
                    }
                });

        System.out.printf("%nOrder Total: $%.2f%n", getTotal());
    }

    public void saveReceipt() {
        String timeStamp = orderTime.format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
        String fileName  = "receipts/" + timeStamp + ".txt";
        int pizzaTemp = 1, drinkTemp = 1, knotsTemp = 1;

        File folder = new File("receipts");
        if (!folder.exists()) {
            folder.mkdir();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("Pizzatopia Receipt");
            writer.newLine();
            writer.write("Date: " + orderTime.format(DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm:ss a")));
            writer.newLine();
            writer.newLine();
            writer.write("Your Order: ");
            writer.newLine();

            for (int i = cart.size() - 1; i >= 0; i--) {
                Item item = cart.get(i);
                if (item instanceof Pizza) {
                    writer.newLine();
                    writer.write("Pizza " + pizzaTemp + ".)\n\t" + item);
                    pizzaTemp++;
                } else if (item instanceof Drink) {
                    writer.newLine();
                    writer.write("Drink " + drinkTemp + ".)\n\t" + item);
                    drinkTemp++;
                } else if (item instanceof GarlicKnots) {
                    writer.newLine();
                    writer.write("Garlic Knots " + knotsTemp + ".)\n\t" + item);
                    knotsTemp++;
                }
            }

            writer.newLine();
            writer.newLine();
            writer.write(String.format("Order Total: $%.2f", getTotal()));
            writer.newLine();
            writer.write("Thank you for visiting Pizzatopia!");
            writer.flush();
            new File(fileName).getParentFile().listFiles();
            System.out.println("\nReceipt saved: " + fileName);

        } catch (IOException e) {
            System.out.println("Error saving receipt: " + e.getMessage());
        }
    }
}
