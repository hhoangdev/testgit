/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package q1;

/**
 *
 * @author ASUS
 */
abstract class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }
    
    public abstract String makeSound();
    
    public String displayInfo(){
        return this.name;
    }
    
}
