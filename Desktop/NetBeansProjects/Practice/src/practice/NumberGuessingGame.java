/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;

/**
 *
 * @author user
 */
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Random random = new Random();
        Scanner s = new Scanner(System.in);

        int numberToGuess = random.nextInt(100) + 1; // ✅ declared here
        int attempts = 0;

        System.out.println("Welcome to the number guessing game!");
        System.out.println("I'm thinking of a number between 1 and 100");

        while (true) {

            System.out.print("Enter your guess: ");
            int userGuess = s.nextInt();
            attempts++;

            if (userGuess == numberToGuess) {
                System.out.println("Congratulations! You guessed the number in "
                        + attempts + " attempts.");
                break;
            } 
            else if (userGuess < numberToGuess) {
                System.out.println("Too low! Try again.");
            } 
            else {
                System.out.println("Too high! Try again.");
            }
        }

        s.close();
    }
}







