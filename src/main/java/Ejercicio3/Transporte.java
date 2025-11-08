package Ejercicio3;
/*1. Define una clase Transporte y crea clases derivadas Bicicleta y Coche.
2. Verifica que ambas clases derivadas puedan sustituir a Transporte sin
 alterar la funcionalidad del programa.
 */

public abstract class Transporte {
    public void mover() {
        System.out.println("Viajo en el transporte.");
    }
}
