/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;

/**
 *
 * @author user
 */
import java.util.ArrayList;
import java.util.Scanner;

// A simple class to group product data together (Encapsulation)
class Product {
    String name;
    double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class ProductBudget {
    public static void main(String[] args) {
        // Create an ArrayList to store Product objects
        ArrayList<Product> cart = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        double totalSum = 0;

        System.out.println("--- Welcome to the Budget Tracker ---");

        // Input loop for 10 products
        for (int i = 1; i <= 10; i++) {
            System.out.println("\nProduct #" + i);
            System.out.print("Enter name: ");
            String name = sc.next(); // Takes product name
            
            System.out.print("Enter price: ");
            double price = sc.nextDouble(); // Takes product price

            // Create a new Product object and add it to the list
            cart.add(new Product(name, price));
        }

        // Processing the list
        System.out.println("\n--- Your total ---");
        for (Product p : cart) {
            System.out.println(p.name + " : " + p.price);
            totalSum += p.price;
        }

        // Budget Logic
        System.out.println("--------------------");
        System.out.println("GRAND TOTAL: " + totalSum);

        if (totalSum > 3000) {
            System.out.println("STATUS: OUT OF BUDGET");
        } else {
            System.out.println("STATUS: GOOD WITHIN BUDGET");
        }

        sc.close();
    }
}
