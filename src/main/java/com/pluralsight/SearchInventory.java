package com.pluralsight;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class SearchInventory {
    public static void main(String[] args) {
        ArrayList<Product> inventory = getInventory();
        Scanner in = new Scanner(System.in);
        boolean done = false;

        System.out.println("Hello user! Welcome to the warehouse");

        while (!done) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("    1- List all products");
            System.out.println("    2- Lookup a product by its id");
            System.out.println("    3- Find all products within a price range");
            System.out.println("    4- Add a new product");
            System.out.println("    5- Quit the application");
            System.out.println("Enter command:");
            int input = in.nextInt();
            in.nextLine();
            switch (input) {
                case 1:
                    listAllItems(inventory);
                    break;
                case 2:
                    System.out.println("Please enter the id");
                    loopUpId(in.nextInt(), inventory);
                    in.nextLine();
                    break;
                case 3:
                    System.out.println("Please enter the price range:");
                    System.out.println("From: $");
                    double from = in.nextDouble();
                    in.nextLine();
                    System.out.println("To: $");
                    double to = in.nextDouble();
                    in.nextLine();
                    findInRange(from, to, inventory);
                    break;
                case 4:
                    addItem(inventory, in);
                    break;
                case 5:
                    done = true;
                    break;
                default:
                    System.out.println("Invalid input, please try again");
                    break;
            }
        }

    }

    public static ArrayList<Product> getInventory() {
        ArrayList<Product> inventory = null;
        try {
            BufferedReader reader = new BufferedReader(new FileReader("inventory.csv"));
            String line;
            inventory = new ArrayList<>();
            while ((line = reader.readLine()) != null) {
                String[] product = line.split("\\|");
                inventory.add(new Product(Integer.parseInt(product[0]), product[1], Double.parseDouble(product[2])));
            }
        } catch (Exception e) {
            System.out.println("Something went wrong");
        }
        return inventory;
    }

    public static void listAllItems(ArrayList<Product> inventory) {
        for (Product product : inventory) {
            System.out.println(product);
        }
    }

    public static void loopUpId(int id, ArrayList<Product> inventory){
        boolean found = false;
        for (Product product : inventory ) {
            if(product.getId()==id){
                System.out.println(product);
                found = true;
                break;
            }
        }
        if(!found) {
            System.out.println("Unfortunately, nothing is found");
        }
    }
    public static void findInRange(double from, double to, ArrayList<Product> inventory){
        for (Product product : inventory ) {
            if(product.getPrice()>from && product.getPrice()<to){
                System.out.println(product);
            }
        }
    }
    public static void addItem(ArrayList<Product> inventory, Scanner in){
        System.out.println("Please enter the id:");
        int id = in.nextInt();
        in.nextLine();
        System.out.println("Please enter the name:");
        String name = in.nextLine();
        System.out.println("Please enter the price");
        double price = in.nextDouble();
        in.nextLine();
        Product product = new Product(id, name, price);
        inventory.add(product);
        System.out.println(name + " has been added to the inventory");

    }
}

