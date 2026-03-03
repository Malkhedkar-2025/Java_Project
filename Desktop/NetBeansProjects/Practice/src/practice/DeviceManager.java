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

// 1. ABSTRACTION: Common behavior for all smart devices
abstract class Device {
    protected String name;
    protected boolean isOn;

    public Device(String name) {
        this.name = name;
        this.isOn = false;
    }

    public abstract void turnOn();
    public abstract void turnOff();
    
    public boolean getStatus() { return isOn; }
}

// 2. ENCAPSULATION & LOGIC: Light with Two-Switch Dependency
class Light extends Device {
    private boolean s1 = false;
    private boolean s2 = false;

    public Light() { super("Smart Light"); }

    // Requirement: If S1 is ON, S2 must be OFF. If S2 is ON, S1 must be OFF.
    public void toggleSwitch(int switchNum, boolean state) {
        if (switchNum == 1) {
            s1 = state;
            if (s1) s2 = false; // Force S2 off if S1 is turned on
        } else if (switchNum == 2) {
            s2 = state;
            if (s2) s1 = false; // Force S1 off if S2 is turned on
        }
        
        // The light is ON if either switch is active
        if (s1 || s2) turnOn();
        else turnOff();
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println("[Light] Glowing. (S1: " + s1 + ", S2: " + s2 + ")");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println("[Light] Off. (S1: " + s1 + ", S2: " + s2 + ")");
    }
}

class Fan extends Device {
    public Fan() { super("Ceiling Fan"); }
    @Override
    public void turnOn() { isOn = true; System.out.println("[Fan] Rotating..."); }
    @Override
    public void turnOff() { isOn = false; System.out.println("[Fan] Stopped."); }
}

class Motor extends Device {
    public Motor() { super("Water Motor"); }
    @Override
    public void turnOn() { isOn = true; System.out.println("[Motor] Pumping water..."); }
    @Override
    public void turnOff() { isOn = false; System.out.println("[Motor] Engine halted."); }
}

// --- MAIN EXECUTION ---
public class DeviceManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Light livingRoomLight = new Light();
        Fan myFan = new Fan();
        Motor waterPump = new Motor();

        System.out.println("--- Light Control (Two-Switch Logic) ---");
        System.out.println("1. Turn on Switch 1");
        System.out.println("2. Turn on Switch 2");
        int choice = sc.nextInt();

        if (choice == 1) {
            livingRoomLight.toggleSwitch(1, true);
        } else if (choice == 2) {
            livingRoomLight.toggleSwitch(2, true);
        }

        System.out.println("\n--- Controlling Other Devices ---");
        myFan.turnOn();
        waterPump.turnOn();
        
        System.out.println("\nFinal Status:");
        System.out.println("Light ON: " + livingRoomLight.getStatus());
        System.out.println("Fan ON: " + myFan.getStatus());
        System.out.println("Motor ON: " + waterPump.getStatus());
        
        sc.close();
    }
}