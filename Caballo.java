/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animals;

/**
 *
 * @author Carla Giovanna
 */
public class Caballo extends Animal {
  public Caballo(String nombre, int edad) {
        super(nombre, edad); //constructor en Animal
    }

    @Override
    public void hacerSonido() {
        System.out.println("hiii hii");
    }

    @Override
    public void moverse() {
        System.out.println(nombre + " galopa en la pradera.");
    }  
}
