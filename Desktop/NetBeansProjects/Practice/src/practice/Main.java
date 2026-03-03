/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;

/**
 *
 * @author user
 */
class Box<T>{
    private T data;
    public void add(T data){
        this.data = data;
    }
    public T get(){
        return data;
    }
}
public class Main{
    public static void main(String[] args){
        Box<String> stringBox = new Box<>();
        stringBox.add("Magical Cake");
        //stringBox.add(10);
        Box<Integer> inBox = new Box<>();
        inBox.add(123);
    }
}