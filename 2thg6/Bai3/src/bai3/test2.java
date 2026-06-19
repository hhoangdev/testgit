/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class test2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        int number = Integer.parseInt(input);
        while (number > 9){
            int numberTemp = 0;
            for (int i =0; i<input.length(); i++){
                
                char c = input.charAt(i);
                numberTemp+= (c - '0');
            }
            number = numberTemp;
            input = String.valueOf(numberTemp);
        }
        
        System.out.println(number);
    }
    
    
    
    
    
}

