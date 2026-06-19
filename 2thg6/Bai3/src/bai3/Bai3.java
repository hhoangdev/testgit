/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Bai3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int soDong = Integer.parseInt(sc.nextLine());
        List<String> inputLine = new ArrayList<>();
        List<String> sb = new ArrayList<>();
        int tong = 0;
        for (int i=0 ; i < soDong; i++) {
            String nhap = sc.nextLine();
            try {
                int number = Integer.parseInt(nhap);
                tong+=number;
            } catch (Exception e) {
                sb.add(nhap);
            }
        }
        System.out.println("Total sum: " + tong);
        System.out.println("Exception: " + String.join(", ", sb) );
        }
}
    
    

