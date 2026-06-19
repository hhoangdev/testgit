/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Bai2 {
   
    public static String toString(int checkSO){
        if (checkSO%2==0){
            return "Even";
        }
        else return "Odd";
            
            
    
    }
    public static void main(String[] args) {
     
        Scanner sc = new  Scanner(System.in);
        int soDong = Integer.parseInt(sc.nextLine());
        List<String> inputLine = new ArrayList<>();
        for (int i=0 ; i < soDong; i++) {
            
            String so_Dong = sc.nextLine();
            inputLine.add(so_Dong);
        }
        for (int i = 0; i < inputLine.size(); i++) {
            
            int so = Integer.parseInt(inputLine.get(i));
             
            System.out.println(toString(so));
        
            
        }
            
  }
    
    
    
}

