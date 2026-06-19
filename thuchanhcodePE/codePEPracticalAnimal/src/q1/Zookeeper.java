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
public class Zookeeper {
    private String name;

    public Zookeeper(String name) {
        this.name = name;
    }
    
    public String feed(Animal a){
        return this.name + " feeds " + a.name;
    }
}
