/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package animals;

/**
 *
 * @author Carla Giovanna
 */
public class Animals {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Animal perro = new Perro("Firulais",3);
        Animal gato = new Gato("Rogelio", 2);
        Animal vaca = new Vaca("Lola", 5);
        Animal caballo = new Caballo("Tornado", 4);
        Animal delfin = new Delfin("Marina", 5);
        Animal mapache = new Mapache("Rocket", 2);
        Animal pajaro = new Pajaro("Pico", 1);

        perro.informacion();
        perro.hacerSonido();
        perro.moverse();
        if (perro instanceof Mascota) {
            Mascota mascota = (Mascota) perro;
            mascota.jugar();
        }


        System.out.println("------");

        gato.informacion ();
        gato.hacerSonido();
        gato.moverse();
        if (gato instanceof Mascota) {
            Mascota mascota = (Mascota) gato;
            mascota.jugar();
        }


        System.out.println("------");

        vaca.informacion ();
        vaca.hacerSonido();
        vaca.moverse();

        System.out.println("------");

        caballo.informacion ();
        caballo.hacerSonido();
        caballo.moverse();

        System.out.println("------");

        delfin.informacion ();
        delfin.hacerSonido();
        delfin.moverse();

        System.out.println("------");

        mapache.informacion ();
        mapache.hacerSonido();
        mapache.moverse();

        System.out.println("------");

        pajaro.informacion ();
        pajaro.hacerSonido();
        pajaro.moverse();
    }
}
