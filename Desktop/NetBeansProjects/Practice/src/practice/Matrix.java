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
public class Matrix {
//    public static void main(String[] args){
//        int i,j;
//        Scanner sc =new Scanner(System.in);
//        int n = sc.nextInt();
//        for(i=0;i<5;i++){
//            char ch='A';
//            for(j=0;j<=i;j++){
//                System.out.print(ch + " ");
//                ch++;
//          for(i=5;i>=1;i--){
//              for(j=i;j<=5;j++){
//                  System.out.println(j+"");
//                
//            } 
//            System.out.println();
//        }
//    }
// 
    
    public static void main(String[] args){
        int i,j;
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter the number of rows");
        int r=sc.nextInt();
        System.out.print("Enter the number of column");
        int c=sc.nextInt();
        for (i=0;i<r;i++){
            for (j=0;j<c;j++){
                if((i+j)%2==0){
                    System.out.print("B"+" ");
                }
                else{
                    System.out.print("W"+" ");
                }
            }
            System.out.println(" ");
        }
    }
    
}
