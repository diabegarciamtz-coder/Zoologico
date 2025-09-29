/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animals;

/**
 *
 * @author Carla Giovanna
 */
public class Vaca extends Animal {
    public Vaca(String nombre, int edad) {
        super(nombre, edad); //constructor en Aniamal
    }

    @Override
    public void hacerSonido() {
        System.out.println("muuu muu");
    }

    @Override
    public void moverse() {
        System.out.println(nombre + " come pasto del prado.");
    }
}
