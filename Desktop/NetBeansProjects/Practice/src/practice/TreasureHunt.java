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
import java.util.Random;

// 1. GENERIC CLASS: Can hold any type of Game Item (Treasure, Trap, etc.)
class GameElement<T> {
    private T type;
    public GameElement(T type) { this.type = type; }
    public T getType() { return type; }
}

// 2. CUSTOM EXCEPTION: For out-of-bounds movement
class InvalidMoveException extends Exception {
    public InvalidMoveException(String message) { super(message); }
}

public class TreasureHunt {
    private static final int SIZE = 5;
    private static String[][] board = new String[SIZE][SIZE];
    private static int playerX = 0, playerY = 0;
    private static int treasureX, treasureY;

    public static void main(String[] args) {
        setupGame();
        Scanner sc = new Scanner(System.in);
        boolean gameRunning = true;

        System.out.println("Welcome to the 5x5 Treasure Hunt!");
        System.out.println("Find the 'T' to win. Use W/A/S/D to move.");

        while (gameRunning) {
            printBoard();
            System.out.print("Move: ");
            String move = sc.next().toUpperCase();

            try {
                processMove(move);
                
                // Check if treasure found
                if (playerX == treasureX && playerY == treasureY) {
                    printBoard();
                    System.out.println("CONGRATULATIONS! You found the generic Treasure!");
                    gameRunning = false;
                }
            } catch (InvalidMoveException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        sc.close();
    }

    private static void setupGame() {
        Random rand = new Random();
        // Place Treasure randomly
        treasureX = rand.nextInt(SIZE);
        treasureY = rand.nextInt(SIZE);
        
        // Ensure treasure isn't on starting position (0,0)
        if (treasureX == 0 && treasureY == 0) treasureX = 1;

        // Initialize board
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                board[i][j] = ".";
            }
        }
    }

    private static void processMove(String move) throws InvalidMoveException {
        int oldX = playerX, oldY = playerY;

        switch (move) {
            case "W" -> playerX--;
            case "S" -> playerX++;
            case "A" -> playerY--;
            case "D" -> playerY++;
            default -> throw new InvalidMoveException("Invalid Key! Use W, A, S, or D.");
        }

        // 3. EXCEPTION HANDLING: Boundary Check
        if (playerX < 0 || playerX >= SIZE || playerY < 0 || playerY >= SIZE) {
            playerX = oldX; // Reset position
            playerY = oldY;
            throw new InvalidMoveException("You hit the wall! Stay inside the 5x5 grid.");
        }
    }

    private static void printBoard() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (i == playerX && j == playerY) System.out.print("P "); // Player
                else System.out.print(". ");
            }
            System.out.println();
        }
    }
}
