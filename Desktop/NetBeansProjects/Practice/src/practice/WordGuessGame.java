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

public class WordGuessGame {

    public static void main(String[] args) {

        String[] words = {"java", "computer", "programming", "developer", "keyboard"};
        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        String word = words[random.nextInt(words.length)];
        char[] guessedWord = new char[word.length()];

        // Initialize with underscores
        for (int i = 0; i < word.length(); i++) {
            guessedWord[i] = '_';
        }

        int guessCount = 0;
        boolean wordGuessed = false;

        System.out.println("🎮 Welcome to the Word Guessing Game!");
        System.out.println("Guess the word letter by letter.");
        System.out.println("No attempt limit! Let's see how many guesses you take.\n");

        while (!wordGuessed) {

            System.out.print("Word: ");
            for (char c : guessedWord) {
                System.out.print(c + " ");
            }

            System.out.print("\nEnter a letter: ");
            char guess = sc.next().toLowerCase().charAt(0);

            guessCount++;   // Count every guess

            boolean found = false;

            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess) {
                    guessedWord[i] = guess;
                    found = true;
                }
            }

            if (found) {
                System.out.println("✅ Correct guess!");
            } else {
                System.out.println("❌ Letter not in word. Try again!");
            }

            // Check if word is fully guessed
            if (word.equals(String.valueOf(guessedWord))) {
                wordGuessed = true;
            }

            System.out.println();
        }

        System.out.println("🎉 Congratulations! You guessed the word: " + word);
        System.out.println("📊 Total guesses taken: " + guessCount);

        sc.close();
    }
}

