package Ejercicio1;

public class Rectangulo extends Figura {

    private double ancho;
    private double alto;

    public Rectangulo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public double calcularArea() {
        // Implementación propia para Rectángulo
        return ancho * alto;
    }

}
