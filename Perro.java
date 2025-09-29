/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animals;

/**
 *
 * @author Carla Giovanna
 */
public class Perro extends Animal implements Mascota { 
    public Perro(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Guau");
    }

    @Override
    public void moverse() {
        System.out.println(nombre + " duerme por el zoologico.");
    }
    
    @Override //este viene de la interfaz Mascota
    public void jugar() {
        System.out.println(nombre + " está jugando a traer la pelota.");
    }

}
