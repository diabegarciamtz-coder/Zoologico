/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package animals;

/**
 *
 * @author Carla Giovanna
 */
public abstract class Animal {
    protected String nombre;
    protected int edad;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void informacion() {
        System.out.println("Tipo de animal: "+this.getClass().getSimpleName() //este obtiene la clase 
                                                                         //y tambien menciona cual es su clase
                +". Nombre: " + nombre +". Tiene la edad de: " + edad+" años");
    }

    public abstract void hacerSonido();
    public abstract void moverse();
}
