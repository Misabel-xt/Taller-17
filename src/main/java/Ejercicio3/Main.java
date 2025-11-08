package Ejercicio3;

public class Main {
    public static void main(String[] args) {
        Transporte t1 = new Bicicleta();
        Transporte t2 = new Coche();

        t1.mover();
        t2.mover();
    }
}
