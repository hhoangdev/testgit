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
public class Lion extends Animal{

    public Lion(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Sound: " + "Roar";
    }
    
}
