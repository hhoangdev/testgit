/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai1;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Bai1 {

   
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int soDong = Integer.parseInt(sc.nextLine());
        
        List<Integer> listSO = new ArrayList<>();
        
        for (int i=0 ; i < soDong; i++) {
            int tong = 0;
            int soDau = sc.nextInt();
            int soCuoi = sc.nextInt();
            sc.nextLine();
            tong = soDau + soCuoi;
            listSO.add(tong);
           
        }
         for (int i = 0; i < listSO.size(); i++) {
             System.out.println(listSO.get(i));
            
        }
            
            
        }
            
}
    
    
    


    
    

