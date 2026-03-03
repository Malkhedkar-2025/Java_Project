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

public class Attendance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Defining the days of the week
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        int presentCount = 0;

        System.out.println("--- Weekly Attendance Entry ---");
        System.out.println("Enter 'P' for Present and 'A' for Absent:");

        // Loop through each day to get attendance
        for (int i = 0; i < days.length; i++) {
            System.out.print(days[i] + ": ");
            char status = sc.next().toUpperCase().charAt(0);

            if (status == 'P') {
                presentCount++;
            } else if (status == 'A') {
                // We don't need to increment anything for absent, 
                // but this block exists per if-else requirements.
            } else {
                System.out.println("Invalid input! Assuming Absent.");
            }
        }

        // Final check for exam eligibility
        System.out.println("\nTotal days present: " + presentCount);

        if (presentCount < 4) {
            System.out.println("Result: Not allowed to write exam.");
        } else {
            System.out.println("Result: Allowed to write exam.");
        }

        sc.close();
    }
}