/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;

/**
 *
 * @author user
 */
public class Exceptionhndling {
    public static void main(String[] args){
        double wallet = 200.0;
        double purchase = 150.0;
        try{
            System.out.println("Attempting to purchase.....");
            if(purchase>wallet){
            throw new Exception("Insuffient balance");
            }
            purchase -= wallet;
            System.out.println("Purchase Successful");
        }
        catch(Exception e){
            System.out.println("Error"+e.getMessage());
            System.out.println("Check the balance");
        }
        finally{
            System.out.println("Final balance"+wallet);
            System.out.println("Close Payment");
        }
        
    }
    
}
