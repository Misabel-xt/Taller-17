package Ejercicio1;

public class Main {
    public static void main(String[] args) {

        Figura f1 = new Circulo(23.4);
        Figura f2 = new Rectangulo(23.7, 12.7);

        System.out.println("El area del circulo es: " + f1.calcularArea());
        System.out.println("El area del triangulo es: " + f2.calcularArea());
    }
}
