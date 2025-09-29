/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animals;

/**
 *
 * @author Carla Giovanna
 */
public class Gato extends Animal implements Mascota{ //implemantamos mascota
    public Gato(String nombre, int edad) {
        super(nombre, edad); //constructor en Animal
    }

    @Override
    public void hacerSonido() {
        System.out.println("Miau miau");
    }

    @Override
    public void moverse() {
        System.out.println(nombre + " se prepara para cazar.");
    }
    
    @Override
    public void jugar() { //por interfaz de mascota
        System.out.println(nombre + " juega con un ratón de peluche.");
    }

}
