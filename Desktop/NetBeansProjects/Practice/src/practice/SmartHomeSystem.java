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

// ABSTRACTION
abstract class Device {
    protected String name;
    protected boolean status = false;

    public Device(String name) { this.name = name; }
    public abstract void turnOn();
    public abstract void turnOff();
    public String getName() { return name; }
    public boolean getStatus() { return status; }
}

// LIGHT with Two-Switch Logic (ENCAPSULATION)
class Light1 extends Device {
    private boolean s1 = false;
    private boolean s2 = false;

    public Light1() { super("Light"); }

    public void operateSwitch(int switchNum) {
        if (switchNum == 1) {
            s1 = true;
            s2 = false; // Rule: S2 must be off if S1 is on
            turnOn();
        } else if (switchNum == 2) {
            s2 = true;
            s1 = false; // Rule: S1 must be off if S2 is on
            turnOn();
        } else {
            s1 = false;
            s2 = false;
            turnOff();
        }
    }

    @Override
    public void turnOn() { status = true; System.out.println("Light is GLOWING via switch logic."); }
    @Override
    public void turnOff() { status = false; System.out.println("Light is OFF."); }
}

// FAN (INHERITANCE)
class Fan extends Device {
    public Fan() { super("Fan"); }
    @Override
    public void turnOn() { status = true; System.out.println("Fan is ROTATING."); }
    @Override
    public void turnOff() { status = false; System.out.println("Fan is STOPPED."); }
}

// MOTOR (INHERITANCE)
class Motor extends Device {
    public Motor() { super("Motor"); }
    @Override
    public void turnOn() { status = true; System.out.println("Motor is COOLING/PUMPING."); }
    @Override
    public void turnOff() { status = false; System.out.println("Motor is SHUT DOWN."); }
}

public class SmartHomeSystem {
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        Light1 light = new Light1();
        Fan fan = new Fan();
        Motor motor = new Motor();

        while (true) {
            System.out.println("\n--- SMART HOME MENU ---");
            System.out.println("Select Device: 1. Light | 2. Fan | 3. Motor | 4. Exit");
            int deviceChoice = reader.nextInt();

            if (deviceChoice == 4) break;

            switch (deviceChoice) {
                case 1: // Light Logic
                    System.out.println("Light Options: 1. S1 ON | 2. S2 ON | 3. Both OFF");
                    int lChoice = reader.nextInt();
                    light.operateSwitch(lChoice);
                    break;

                case 2: // Fan Logic
                    System.out.println("Fan Options: 1. Turn ON | 2. Turn OFF");
                    if (reader.nextInt() == 1) fan.turnOn(); else fan.turnOff();
                    break;

                case 3: // Motor Logic
                    System.out.println("Motor Options: 1. Turn ON | 2. Turn OFF");
                    if (reader.nextInt() == 1) motor.turnOn(); else motor.turnOff();
                    break;

                default:
                    System.out.println("Invalid Selection.");
            }
            
            // Display Status using POLYMORPHISM
            System.out.println("Current Status -> Light: " + light.getStatus() + 
                               " | Fan: " + fan.getStatus() + 
                               " | Motor: " + motor.getStatus());
        }
        reader.close();
        System.out.println("System Powered Down.");
    }
}
