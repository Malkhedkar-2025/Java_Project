/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;

/**
 *
 * @author user
 */
import java.io.IOException;

// Custom Exception for Business Logic
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class BankAccount {
    private String accountHolder;
    private double balance;

    public BankAccount(String name, double initialBalance) {
        this.accountHolder = name;
        this.balance = initialBalance;
    }

    // Method to simulate a transaction with Network and Balance checks
    public void withdraw(double amount, boolean isNetworkStable) 
           throws InsufficientFundsException, IOException {
        
        System.out.println("\n--- Initiating Withdrawal of $" + amount + " ---");

        // 1. Check Network Connectivity
        if (!isNetworkStable) {
            throw new IOException("Network Failure: Connection lost to Central Server.");
        }

        // 2. Check Balance
        if (amount > balance) {
            throw new InsufficientFundsException("Transaction Denied: Balance cannot go negative.");
        }

        // 3. Process Transaction
        balance -= amount;
        System.out.println("Success! New Balance: $" + balance);
    }

    public double getBalance() { return balance; }
}

public class BankManager {
    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount("Alex", 1000.0);

        // Simulation Scenarios
        try {
            // Scenario A: Successful Transaction
           // myAccount.withdraw(200, true);

            // Scenario B: Network Failure
             myAccount.withdraw(100, false); 

            // Scenario C: Insufficient Funds (Negative Balance check)
            myAccount.withdraw(1500, true);

        } catch (InsufficientFundsException e) {
            // Specifically handling balance issues
            System.err.println("ALARM: " + e.getMessage());
        } catch (IOException e) {
            // Specifically handling network/hardware issues
            System.err.println("RETRY: " + e.getMessage());
        } catch (Exception e) {
            // Catching any other unexpected errors
            System.err.println("General Error: " + e.getMessage());
        } finally {
            // 4. Final Message: Always executes regardless of error
            System.out.println("\n[Final System Message]: Session terminated safely.");
            System.out.println("Remaining Balance in Records: $" + myAccount.getBalance());
        }
    }
}
