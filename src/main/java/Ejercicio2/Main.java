package Ejercicio2;

public class Main {
    public static void main(String[] args) {
        CuentaAhorros c1 = new CuentaAhorros(1270000);

        System.out.println("Saldo inicial: " + c1.getSaldo());

        c1.depositar(500000);
        c1.retirar(476899);

    }
}
