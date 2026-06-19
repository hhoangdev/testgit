/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai3;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soDong = Integer.parseInt(sc.nextLine());
        List<String> printOutput = new ArrayList<>();
        List<String> inputLine = new ArrayList<>();
        
        for (int i = 0; i < soDong; i++) {
            inputLine.add(sc.nextLine());
            
        }
        
        for(int i = 0; i < soDong; i++){
            int number = Integer.parseInt(inputLine.get(i));
            if (number == 0) printOutput.add("0");
            else if (number == 1) printOutput.add("1");
            else {
                int soDau = 0;
                int soHai = 1;
                int soCuoi = 0;
            
                for (int j=2; j<=number; j++){ 
                    soCuoi = soDau + soHai;
                    soDau = soHai;
                    soHai = soCuoi;
                
                
                
                }
                printOutput.add(String.valueOf(soCuoi));
            }
                    
            
                  
        }
        System.out.println(String.join("\n", printOutput));
        
    }
    
}
