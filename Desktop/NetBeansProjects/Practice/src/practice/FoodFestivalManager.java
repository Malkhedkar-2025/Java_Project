/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;

/**
 *
 * @author user
 */
import java.util.*;

// A simple class to represent a Food Stall
class Stall {
    String name;
    String specialDish;

    public Stall(String name, String specialDish) {
        this.name = name;
        this.specialDish = specialDish;
    }

    @Override
    public String toString() {
        return name + " (Specialty: " + specialDish + ")";
    }
}

public class FoodFestivalManager {
    public static void main(String[] args) {
        // 1. ArrayList: Store all food stalls (Fast access/listing)
        List<Stall> allStalls = new ArrayList<>();
        
        // 2. Vector: Chefs update the Menu (Thread-safe for busy kitchens)
        Vector<String> todaysSpecialMenu = new Vector<>();
        
        // 3. Queue: Customer Line (FIFO - First In, First Out)
        Queue<String> customerLine = new LinkedList<>();
        
        // 4. Stack: Forgetful Customer (LIFO - Last visited is first to go back)
        Stack<String> lastVisitedStalls = new Stack<>();
        
        // 5. LinkedList: Daily History (Efficient addition at the end)
        LinkedList<String> festivalHistory = new LinkedList<>();

        // --- OPERATIONS ---

        // Adding Stalls (ArrayList)
        allStalls.add(new Stall("Dragon Grill", "Fire Wings"));
        allStalls.add(new Stall("Mystic Sweets", "Unicorn Donuts"));
        
        // Chefs update specials (Vector)
        todaysSpecialMenu.add("Fire Wings");
        todaysSpecialMenu.add("Unicorn Donuts");

        // Customers joining the line (Queue)
        customerLine.add("Alice");
        customerLine.add("Bob");
        customerLine.add("Charlie");

        System.out.println("--- Festival Opening ---");
        
        // Serving Customers (Queue)
        while (!customerLine.isEmpty()) {
            String customer = customerLine.poll();
            System.out.println("\nServing Customer: " + customer);

            // Simulation: Customer visits stalls
            String visited = allStalls.get(0).name;
            System.out.println(customer + " visited " + visited);
            
            // Tracking for the 'Forgetful' logic (Stack)
            lastVisitedStalls.push(visited); 
            
            // Record in History (LinkedList)
            festivalHistory.add(customer + " visited " + visited + " at " + new Date());
        }

        // Forgetful Customer Logic (Stack)
        System.out.println("\n--- Emergency! A customer forgot their bag! ---");
        if (!lastVisitedStalls.isEmpty()) {
            System.out.println("Returning to the last stall visited: " + lastVisitedStalls.pop());
        }

        // Show Daily History (LinkedList)
        System.out.println("\n--- Daily Festival History Log ---");
        for (String entry : festivalHistory) {
            System.out.println(entry);
        }
    }
}
