/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package q1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q1 {
    // Change the name of input and output file based on practical paper
    String inputFile = "input.txt";
    String outputFile = "output.txt";
    List<String> inputLines = new ArrayList<>();
    ArrayList<Animal> arrAnimal = new ArrayList<>();
    List<String> writeOutput = new ArrayList<>();
    
    String fi, fo;

    /**
     * Set input and output file for automatic rating
     * 
     * @param args path of input file and path of output file
     */
    public void setFile(String[] args) {
        fi = args.length >= 2 ? args[0] : inputFile;
        fo = args.length >= 2 ? args[1] : outputFile;
    }

    /**
     * Reads data from input file
     */
    public void read() {
        try (Scanner sc = new Scanner(new File(fi))) {
            while(sc.hasNextLine()){
                inputLines.add(sc.nextLine());
            }
            sc.close();
        } catch (FileNotFoundException ex) {
            System.out.println("Input Exception # " + ex);
        }
    }
    // --END FIXED PART----------------------------

    // ALGORITHM - @STUDENT: ADD YOUROWN METHODS HERE (IF NEED):

    // --FIXED PART - DO NOT EDIT ANY THINGS HERE--
    // --START FIXED PART--------------------------
    /**
     * Main algorithm
     */
    public void solve() {
        
       int numberLine = writeOutput.size();
       
       String[] p = inputLines.get(0).split("\\s+");
       int testCase = Integer.parseInt(p[0].trim());
       
       switch (testCase){
           case 1:
               for (int i =1; i<inputLines.size(); i++){
                   String[] temp = inputLines.get(i).split("\\s+");
                   String name = temp[1].trim();
                   String testClass = temp[0].trim();
                   if (testClass.equals("Lion")){
                       Lion lion = new Lion(name);
                       writeOutput.add(lion.makeSound());
                   }
                   else if (testClass.equals("Elephant")) {
                       Elephant elephant = new Elephant(name);
                       writeOutput.add(elephant.displayInfo());
                       writeOutput.add(elephant.makeSound());
                       
                       
                   }
                   
               }
               break;
               
            case 2:
                for (int i =1; i<inputLines.size(); i++){
                   String[] temp = inputLines.get(i).split("\\s+");
                   String name = temp[1].trim();
                   Elephant elephant = new Elephant(name);
                   writeOutput.add(elephant.displayInfo());
                   writeOutput.add(elephant.makeSound());
                   writeOutput.add("This is a big animal");
                }   
               break;
            case 3:
                for (int i = 1; i<inputLines.size();i+=2){
                    String peopleName = inputLines.get(i);
                    String[] temp = inputLines.get(i+1).split("\\s+");
                    Zookeeper zookeeper = new Zookeeper(peopleName);
                    
                    String name = temp[1].trim();
                    if (temp[0].equals("Lion")){
                        Animal lion = new Lion(name);
                        writeOutput.add(zookeeper.feed(lion));
                      
                    }
                    
                    else {
                        Animal elephant = new Elephant(name);
                        writeOutput.add(zookeeper.feed(elephant));
                    }
                }
                break;
                
            case 4:
                int lionCount = 0;
                for (int i=1; i<inputLines.size(); i++){
                    String[] temp = inputLines.get(i).split("\\s+");
                    if (temp[0].equals("Lion")) lionCount+=1;
                            
                }
                writeOutput.add(String.valueOf(lionCount));
                break;
       }
       
    }

    /**
     * Write result into output file
     */
    public void printResult() {
        try {
            FileWriter fw = new FileWriter(fo);
            fw.write(String.join("\n", writeOutput));
            fw.flush();
            fw.close();
        } catch (IOException ex) {
            System.out.println("Output Exception # " + ex);
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Q1 q = new Q1();
        q.setFile(args);
        q.read();
        q.solve();
        q.printResult();
    }
    // --END FIXED PART----------------------------
}
