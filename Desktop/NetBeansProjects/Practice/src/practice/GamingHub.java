/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;

/**
 *
 * @author user
 */
import java.util.Scanner;

// 1. ABSTRACTION: Interface ensures all games have Start and Stop logic
interface Game {
    void startGame();
    void stopGame();
    int getCreditCost();
    String getGameName();
}

// 2. ENCAPSULATION: Protecting the Player's wallet and membership
class Player {
    private String name;
    private double walletBalance; // Private to prevent direct modification

    public Player(String name, double initialDeposit) {
        this.name = name;
        this.walletBalance = initialDeposit;
    }

    public double getBalance() {
        return walletBalance;
    }

    // Controlled method to deduct money (Logic check included)
    public boolean payForGame(int credits) {
        if (walletBalance >= credits) {
            walletBalance -= credits;
            System.out.println("Payment Successful. Credits deducted: " + credits);
            return true;
        } else {
            System.out.println("Insufficient funds! Please add money to your wallet.");
            return false;
        }
    }
}

// 3. INHERITANCE: Concrete classes implementing the Game interface
class RacingGame implements Game {
    public void startGame() { System.out.println("Vroom! Racing engine started..."); }
    public void stopGame() { System.out.println("Race finished. Checking lap times."); }
    public int getCreditCost() { return 50; }
    public String getGameName() { return "Formula 1 Racing"; }
}

class ShootingGame implements Game {
    public void startGame() { System.out.println("Targets locked. Weapons hot!"); }
    public void stopGame() { System.out.println("Mission accomplished. Accuracy: 85%"); }
    public int getCreditCost() { return 30; }
    public String getGameName() { return "Sniper Elite"; }
}

class VRGame implements Game {
    public void startGame() { System.out.println("Initializing VR Headset... Entering Metaverse."); }
    public void stopGame() { System.out.println("Disconnecting VR... Please remove headset."); }
    public int getCreditCost() { return 100; }
    public String getGameName() { return "Virtual Odyssey"; }
}

// --- Execution ---
public class GamingHub {
    public static void main(String[] args) {
        Player player1 = new Player("Alex", 150.0); // Membership & Wallet
        
        // 4. POLYMORPHISM: Using the same reference 'currentGame' to run different games
        Game currentGame; 
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Gaming Hub! Balance: " + player1.getBalance());
        System.out.println("Choose: 1. Racing (50c) | 2. Shooting (30c) | 3. VR (100c)");
        
        int choice = sc.nextInt();

        switch (choice) {
            case 1 -> currentGame = new RacingGame();
            case 2 -> currentGame = new ShootingGame();
            case 3 -> currentGame = new VRGame();
            default -> {
                System.out.println("Invalid choice.");
                return;
            }
        }

        // Common way to start and stop any game using the 'currentGame' reference
        System.out.println("Selected: " + currentGame.getGameName());
        
        if (player1.payForGame(currentGame.getCreditCost())) {
            currentGame.startGame();
            System.out.println("... Playing ...");
            currentGame.stopGame();
            System.out.println("Remaining Balance: " + player1.getBalance());
        }
    }
}
