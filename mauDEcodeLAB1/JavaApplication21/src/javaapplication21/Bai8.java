/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication21;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Bai8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> inSo = new ArrayList<>();
        int soDong = Integer.parseInt(sc.nextLine());
        
        for (int i = 0; i < soDong; i++) {
            int minNumber = Integer.MAX_VALUE;
            int firstNumber = sc.nextInt();
            int secondNumber = sc.nextInt();
            int thirdNumber = sc.nextInt();
            sc.nextLine();
            
            if (minNumber > firstNumber) minNumber = firstNumber;
            if (minNumber > secondNumber) minNumber = secondNumber;
            if (minNumber > thirdNumber) minNumber = thirdNumber;
            
            inSo.add(minNumber);
            
        }
        
        for (int i = 0; i < inSo.size(); i++) {
            System.out.println(inSo.get(i));
            
        }
        
    }
    
}
